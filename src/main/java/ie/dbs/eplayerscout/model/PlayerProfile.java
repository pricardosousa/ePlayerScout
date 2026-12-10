
package ie.dbs.eplayerscout.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import jakarta.persistence.OneToOne;
import jakarta.persistence.JoinColumn;
@Entity
public class PlayerProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Nickname is required")
    @Size(max = 50, message = "Nickname cannot exceed 50 characters")
    private String nickname;

    @NotBlank(message = "Real name is required")
    @Size(max = 100, message = "Real name cannot exceed 100 characters")
    private String realName;

    @NotBlank(message = "Please select a platform")
    private String platform;

    @NotBlank(message = "Favourite game is required")
    @Size(max = 100, message = "Game name cannot exceed 100 characters")
    private String favouriteGame;

    @NotNull(message = "Number of wins is required")
    @Min(value = 0, message = "Wins cannot be negative")
    private Integer wins;

    @NotNull(message = "Number of losses is required")
    @Min(value = 0, message = "Losses cannot be negative")
    private Integer losses;
    // Link the player profile to a registered user account
    @OneToOne
    @JoinColumn(name = "user_id", unique = true)
    private AppUser user;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public String getRealName() {
        return realName;
    }

    public void setRealName(String realName) {
        this.realName = realName;
    }

    public String getPlatform() {
        return platform;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }

    public String getFavouriteGame() {
        return favouriteGame;
    }

    public void setFavouriteGame(String favouriteGame) {
        this.favouriteGame = favouriteGame;
    }

    public Integer getWins() {
        return wins;
    }

    public void setWins(Integer wins) {
        this.wins = wins;
    }

    public Integer getLosses() {
        return losses;
    }

    public void setLosses(Integer losses) {
        this.losses = losses;
    }

    public PlayerProfile() {


    }
    public AppUser getUser() {
        return user;
    }

    public void setUser(AppUser user) {
        this.user = user;
    }
}
