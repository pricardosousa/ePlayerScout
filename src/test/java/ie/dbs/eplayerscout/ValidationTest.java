package ie.dbs.eplayerscout;

import ie.dbs.eplayerscout.model.PlayerProfile;
import ie.dbs.eplayerscout.model.ScoutEvaluation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class ValidationTest {

    private static final ValidatorFactory factory =
            Validation.buildDefaultValidatorFactory();

    private static final Validator validator =
            factory.getValidator();

    // Create a valid player for testing
    private PlayerProfile createValidPlayer() {

        PlayerProfile player = new PlayerProfile();

        player.setNickname("TestPlayer");
        player.setRealName("John Smith");
        player.setPlatform("PC");
        player.setFavouriteGame("Valorant");
        player.setWins(90);
        player.setLosses(30);

        return player;
    }

    // Test an empty nickname
    @Test
    void shouldRejectEmptyNickname() {

        PlayerProfile player = createValidPlayer();

        player.setNickname("");

        assertTrue(
                !validator.validateProperty(player, "nickname").isEmpty()
        );
    }

    // Test a negative number of wins
    @Test
    void shouldRejectNegativeWins() {

        PlayerProfile player = createValidPlayer();

        player.setWins(-5);

        assertTrue(
                !validator.validateProperty(player, "wins").isEmpty()
        );
    }

    // Test a valid player profile
    @Test
    void shouldAcceptValidPlayer() {

        PlayerProfile player = createValidPlayer();

        assertTrue(validator.validate(player).isEmpty());
    }

    // Test a rating above the maximum
    @Test
    void shouldRejectRatingAboveTen() {

        ScoutEvaluation evaluation = new ScoutEvaluation();

        evaluation.setTechnicalSkill(11);

        assertTrue(
                !validator.validateProperty(
                        evaluation, "technicalSkill").isEmpty()
        );
    }

    // Test a rating below the minimum
    @Test
    void shouldRejectRatingBelowOne() {

        ScoutEvaluation evaluation = new ScoutEvaluation();

        evaluation.setTechnicalSkill(0);

        assertTrue(
                !validator.validateProperty(
                        evaluation, "technicalSkill").isEmpty()
        );
    }

    // Release validation resources
    @AfterAll
    static void closeFactory() {

        factory.close();
    }
}