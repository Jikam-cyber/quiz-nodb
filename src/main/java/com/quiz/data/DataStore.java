package com.quiz.data;

import com.quiz.model.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

/**
 * Remplace complètement la base de données.
 * Toutes les données sont stockées en mémoire (ArrayList).
 * Les données sont réinitialisées au redémarrage de l'application.
 */
@Component
public class DataStore {

    // ── Compteurs d'ID auto-incrémentés ──────────────────────────────────────
    private final AtomicLong userIdSeq     = new AtomicLong(1);
    private final AtomicLong categoryIdSeq = new AtomicLong(1);
    private final AtomicLong questionIdSeq = new AtomicLong(1);
    private final AtomicLong resultIdSeq   = new AtomicLong(1);

    // ── Stockage en mémoire ───────────────────────────────────────────────────
    private final List<User>     users      = new ArrayList<>();
    private final List<Category> categories = new ArrayList<>();
    private final List<Question> questions  = new ArrayList<>();
    private final List<Result>        results    = new ArrayList<>();

    // ── Initialisation avec des données de démonstration ─────────────────────
    public DataStore() {
        initCategories();
        initQuestions();
        initAdminUser();
    }

    // ═════════════════════════════════════════════════════════════════════════
    // USERS
    // ═════════════════════════════════════════════════════════════════════════
    public List<User> getUsers() { return users; }

    public Optional<User> findUserById(Long id) {
        return users.stream().filter(u -> u.getId().equals(id)).findFirst();
    }

    public Optional<User> findUserByEmail(String email) {
        return users.stream()
                .filter(u -> u.getEmail().equalsIgnoreCase(email))
                .findFirst();
    }

    public boolean emailExists(String email) {
        return users.stream().anyMatch(u -> u.getEmail().equalsIgnoreCase(email));
    }

    public User saveUser(User user) {
        if (user.getId() == null) {
            user.setId(userIdSeq.getAndIncrement());
            users.add(user);
        } else {
            users.replaceAll(u -> u.getId().equals(user.getId()) ? user : u);
        }
        return user;
    }

    public void deleteUser(Long id) {
        users.removeIf(u -> u.getId().equals(id));
        results.removeIf(r -> r.getUserId().equals(id));
    }

    // ═════════════════════════════════════════════════════════════════════════
    // CATEGORIES
    // ═════════════════════════════════════════════════════════════════════════
    public List<Category> getCategories() { return categories; }

    public Optional<Category> findCategoryById(Long id) {
        return categories.stream().filter(c -> c.getId().equals(id)).findFirst();
    }

    public Category saveCategory(Category cat) {
        if (cat.getId() == null) {
            cat.setId(categoryIdSeq.getAndIncrement());
            categories.add(cat);
        } else {
            categories.replaceAll(c -> c.getId().equals(cat.getId()) ? cat : c);
        }
        return cat;
    }

    public void deleteCategory(Long id) {
        categories.removeIf(c -> c.getId().equals(id));
        questions.removeIf(q -> q.getCategoryId().equals(id));
    }

    // ═════════════════════════════════════════════════════════════════════════
    // QUESTIONS
    // ═════════════════════════════════════════════════════════════════════════
    public List<Question> getQuestions() { return questions; }

    public List<Question> getQuestionsByCategory(Long categoryId) {
        return questions.stream()
                .filter(q -> q.getCategoryId().equals(categoryId))
                .collect(Collectors.toList());
    }

    public List<Question> getRandomQuestions(Long categoryId, int max) {
        List<Question> list = new ArrayList<>(getQuestionsByCategory(categoryId));
        Collections.shuffle(list);
        return list.stream().limit(max).collect(Collectors.toList());
    }

    public Optional<Question> findQuestionById(Long id) {
        return questions.stream().filter(q -> q.getId().equals(id)).findFirst();
    }

    public Question saveQuestion(Question q) {
        if (q.getId() == null) {
            q.setId(questionIdSeq.getAndIncrement());
            questions.add(q);
        } else {
            questions.replaceAll(existing -> existing.getId().equals(q.getId()) ? q : existing);
        }
        return q;
    }

    public void deleteQuestion(Long id) {
        questions.removeIf(q -> q.getId().equals(id));
    }

    // ═════════════════════════════════════════════════════════════════════════
    // RESULTS
    // ═════════════════════════════════════════════════════════════════════════
    public List<Result> getResults() { return results; }

    public List<Result> getResultsByUser(Long userId) {
        return results.stream()
                .filter(res -> res.getUserId().equals(userId))
                .sorted(Comparator.comparing(Result::getDateQuiz).reversed())
                .collect(Collectors.toList());
    }

    public List<Result> getTopScores() {
        return results.stream()
                .sorted(Comparator.comparingDouble(Result::getPourcentage).reversed())
                .collect(Collectors.toList());
    }

    public Result saveResult(Result result) {
        result.setId(resultIdSeq.getAndIncrement());
        results.add(result);
        return result;
    }

    // ═════════════════════════════════════════════════════════════════════════
    // DONNÉES INITIALES
    // ═════════════════════════════════════════════════════════════════════════
    private void initAdminUser() {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        // Compte admin: admin@quiz.ht / admin123
        User admin = new User(userIdSeq.getAndIncrement(), "Admin", "Super",
                "admin@quiz.ht", encoder.encode("admin123"), "ADMIN");
        users.add(admin);
        // Compte utilisateur démo: demo@quiz.ht / demo123
        User demo = new User(userIdSeq.getAndIncrement(), "Pierre", "Jean",
                "demo@quiz.ht", encoder.encode("demo123"), "USER");
        users.add(demo);
    }

    private void initCategories() {
        categories.add(new Category(categoryIdSeq.getAndIncrement(),
                "Histoire d'Haïti", "Histoire, culture et héros d'Haïti", "🇭🇹"));
        categories.add(new Category(categoryIdSeq.getAndIncrement(),
                "Mathématiques", "Arithmétique, algèbre et géométrie", "🔢"));
        categories.add(new Category(categoryIdSeq.getAndIncrement(),
                "Connaissance Générale", "Sciences, géographie et culture mondiale", "🌍"));
    }

    private void initQuestions() {
        long q = questionIdSeq.getAndIncrement();

        // ── Histoire d'Haïti (catégorie 1) ──────────────────────────────────
        questions.add(new Question(q++, "En quelle année Haïti a déclaré son indépendance ?",
                "1791", "1804", "1820", "1844", "B", 1L));
        questions.add(new Question(q++, "Qui était le premier président d'Haïti ?",
                "Toussaint Louverture", "Jean-Jacques Dessalines", "Jean-Pierre Boyer", "Alexandre Pétion", "B", 1L));
        questions.add(new Question(q++, "Quel héros fut capturé et emprisonné en France ?",
                "Henri Christophe", "Jean-Jacques Dessalines", "Toussaint Louverture", "Alexandre Pétion", "C", 1L));
        questions.add(new Question(q++, "Comment s'appelle la forteresse de Henri Christophe ?",
                "Fort Dimanche", "La Citadelle Laferrière", "Fort Jacques", "Fort National", "B", 1L));
        questions.add(new Question(q++, "Quelle est la capitale d'Haïti ?",
                "Cap-Haïtien", "Les Cayes", "Gonaïves", "Port-au-Prince", "D", 1L));
        questions.add(new Question(q++, "En quelle année a eu lieu le séisme dévastateur ?",
                "2008", "2009", "2010", "2011", "C", 1L));
        questions.add(new Question(q++, "De quelles couleurs est composé le drapeau haïtien ?",
                "Rouge et jaune", "Bleu et rouge horizontal", "Vert et rouge", "Noir et rouge", "B", 1L));
        questions.add(new Question(q++, "Qui a fondé la ville de Cap-Haïtien ?",
                "Jean-Jacques Dessalines", "Les Espagnols", "Les Français", "Christophe Colomb", "C", 1L));
        questions.add(new Question(q++, "Quel est le nom de la monnaie officielle d'Haïti ?",
                "Peso", "Dollar", "Gourde", "Franc", "C", 1L));
        questions.add(new Question(q++, "Quelle bataille a conduit à l'indépendance d'Haïti ?",
                "Bataille de Vertières", "Bataille de Crête-à-Pierrot", "Bataille de Saint-Marc", "Bataille du Bois Caïman", "A", 1L));

        // ── Mathématiques (catégorie 2) ─────────────────────────────────────
        questions.add(new Question(q++, "Quel est le résultat de 15 × 8 ?",
                "110", "120", "125", "115", "B", 2L));
        questions.add(new Question(q++, "Combien font 144 ÷ 12 ?",
                "10", "11", "12", "13", "C", 2L));
        questions.add(new Question(q++, "Quelle est la valeur de √144 ?",
                "11", "12", "13", "14", "B", 2L));
        questions.add(new Question(q++, "Périmètre d'un carré de côté 7 cm ?",
                "14 cm", "21 cm", "28 cm", "49 cm", "C", 2L));
        questions.add(new Question(q++, "Combien vaut 3⁴ (3 puissance 4) ?",
                "12", "64", "81", "36", "C", 2L));
        questions.add(new Question(q++, "Si x + 5 = 12, quelle est la valeur de x ?",
                "5", "6", "7", "8", "C", 2L));
        questions.add(new Question(q++, "Quel est le PGCD de 24 et 36 ?",
                "6", "8", "12", "18", "C", 2L));
        questions.add(new Question(q++, "Triangle rectangle côtés 3 et 4, l'hypoténuse mesure ?",
                "5", "6", "7", "8", "A", 2L));
        questions.add(new Question(q++, "Quel est 25% de 200 ?",
                "25", "40", "50", "75", "C", 2L));
        questions.add(new Question(q++, "Combien de degrés dans chaque angle d'un triangle équilatéral ?",
                "45°", "60°", "90°", "120°", "B", 2L));

        // ── Connaissance Générale (catégorie 3) ─────────────────────────────
        questions.add(new Question(q++, "Quelle est la plus grande planète du système solaire ?",
                "Saturne", "Neptune", "Jupiter", "Uranus", "C", 3L));
        questions.add(new Question(q++, "En quelle année l'homme a marché sur la Lune ?",
                "1965", "1967", "1969", "1971", "C", 3L));
        questions.add(new Question(q++, "Quelle est la langue la plus parlée dans le monde ?",
                "Anglais", "Espagnol", "Mandarin", "Hindi", "C", 3L));
        questions.add(new Question(q++, "Quelle est la formule chimique de l'eau ?",
                "HO", "H2O", "H2O2", "OH", "B", 3L));
        questions.add(new Question(q++, "Combien de continents y a-t-il sur Terre ?",
                "5", "6", "7", "8", "C", 3L));
        questions.add(new Question(q++, "Qui a inventé le téléphone ?",
                "Thomas Edison", "Alexander Graham Bell", "Nikola Tesla", "Benjamin Franklin", "B", 3L));
        questions.add(new Question(q++, "Quelle est la capitale du Canada ?",
                "Toronto", "Montréal", "Vancouver", "Ottawa", "D", 3L));
        questions.add(new Question(q++, "Quel est le plus long fleuve du monde ?",
                "Amazone", "Mississippi", "Nil", "Congo", "C", 3L));
        questions.add(new Question(q++, "En quelle année a été fondée l'ONU ?",
                "1944", "1945", "1946", "1947", "B", 3L));
        questions.add(new Question(q++, "Combien d'os dans le corps humain adulte ?",
                "186", "196", "206", "216", "C", 3L));

        // Mise à jour du compteur
        questionIdSeq.set(q);
    }
}
