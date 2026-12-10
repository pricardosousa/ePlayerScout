package ie.dbs.eplayerscout;

import ie.dbs.eplayerscout.model.PlayerProfile;
import ie.dbs.eplayerscout.service.PlayerProfileService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PlayerProfileServiceTest {

    private final PlayerProfileService playerService =
            new PlayerProfileService(null);

    // Test the total number of matches
    @Test
    void calculateTotalMatches() {

        PlayerProfile player = new PlayerProfile();

        player.setWins(90);
        player.setLosses(30);

        assertEquals(120,
                playerService.calculateTotalMatches(player));
    }

    // Test the win rate percentage
    @Test
    void calculateWinRate() {

        PlayerProfile player = new PlayerProfile();

        player.setWins(90);
        player.setLosses(30);

        assertEquals(75.0,
                playerService.calculateWinRate(player), 0.01);
    }

    // Test the win rate when no matches have been played
    @Test
    void calculateWinRateWithZeroMatches() {

        PlayerProfile player = new PlayerProfile();

        player.setWins(0);
        player.setLosses(0);

        assertEquals(0.0,
                playerService.calculateWinRate(player), 0.01);
    }
}