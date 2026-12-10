package ie.dbs.eplayerscout.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Max;

@Entity
public class ScoutEvaluation {
    // User responsible for the evaluation
    @ManyToOne
    @JoinColumn(name = "scout_id")
    private AppUser scout;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Scout name is required")
    private String scoutName;

    @NotNull(message = "Technical skill is required")
    @Min(value = 1, message = "Technical skill must be at least 1")
    @Max(value = 10, message = "Technical skill cannot exceed 10")
    private Integer technicalSkill;

    @NotNull(message = "Teamwork is required")
    @Min(value = 1, message = "Teamwork must be at least 1")
    @Max(value = 10, message = "Teamwork cannot exceed 10")
    private Integer teamwork;

    @NotNull(message = "Communication is required")
    @Min(value = 1, message = "Communication must be at least 1")
    @Max(value = 10, message = "Communication cannot exceed 10")
    private Integer communication;
    private String comments;
    @ManyToOne(optional = false)
    @JoinColumn(name = "player_id", nullable = false)
    private PlayerProfile player;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getScoutName() {
        return scoutName;
    }

    public void setScoutName(String scoutName) {
        this.scoutName = scoutName;
    }

    public Integer getTechnicalSkill() {
        return technicalSkill;
    }

    public void setTechnicalSkill(Integer technicalSkill) {
        this.technicalSkill = technicalSkill;
    }

    public Integer getTeamwork() {
        return teamwork;
    }

    public void setTeamwork(Integer teamwork) {
        this.teamwork = teamwork;
    }

    public Integer getCommunication() {
        return communication;
    }

    public void setCommunication(Integer communication) {
        this.communication = communication;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    public PlayerProfile getPlayer() {
        return player;
    }

    public void setPlayer(PlayerProfile player) {
        this.player = player;
    }

    public ScoutEvaluation() {

    }public AppUser getScout() {
        return scout;
    }

    public void setScout(AppUser scout) {
        this.scout = scout;
    }
}