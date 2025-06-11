package eapli.shodrone.showmanagement.domain.entities;

import eapli.framework.domain.model.AggregateRoot;
import eapli.shodrone.dronemanagement.domain.Drone;
import eapli.shodrone.showmanagement.domain.valueObjects.ShowProposalStatus;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
public class ShowProposal implements AggregateRoot<Long> {

    private static final double BASE_INSURANCE_PRICE = 50.0;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "date_proposal", nullable = false)
    private LocalDate date;

    @Column(name = "proposal_time", nullable = false)
    private LocalTime time;

    @Enumerated(EnumType.STRING)
    private ShowProposalStatus status;

    @ManyToOne(optional = false)
    private ShowRequest showRequest;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "show_proposal_id")
    private List<Drone> drones = new ArrayList<>();

    @Column(name = "video_link")
    private String videoLink;

    @OneToMany(mappedBy = "showProposal", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<SequenceOfFigures> sequencesOfFigures = new ArrayList<>();

    @Column(name = "feedback")
    private String feedback;

    @Column(name = "collaborator_name", nullable = false)
    private String collaboratorName;

    @Column(name = "insurance")
    private int insurance;

    protected ShowProposal() {
    }

    public ShowProposal(LocalDate date, LocalTime time, ShowProposalStatus status, ShowRequest showRequest, List<Drone> drones, String collaboratorName) {
        if (collaboratorName == null || collaboratorName.isBlank()) {
            throw new IllegalArgumentException("Collaborator name cannot be null or blank");
        }
        if (date == null || !date.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Date must be in the future and cannot be null");
        }
        if (time == null) throw new IllegalArgumentException("Time cannot be null");
        if (status == null) throw new IllegalArgumentException("Status cannot be null");
        if (showRequest == null) throw new IllegalArgumentException("ShowRequest cannot be null");
        if (drones == null || drones.isEmpty()) throw new IllegalArgumentException("Drones list cannot be null or empty");

        int inventoryLimit = showRequest.numberDrones().numberDrones();
        if (drones.size() > inventoryLimit) {
            throw new IllegalArgumentException("Number of drones exceeds the inventory limit");
        }

        this.collaboratorName = collaboratorName;
        this.date = date;
        this.time = time;
        this.status = status;
        this.showRequest = showRequest;
        this.drones = drones;
        this.insurance = (int) (BASE_INSURANCE_PRICE * drones.size());
    }

    public LocalDate date() {
        return date;
    }

    public LocalTime time() {
        return time;
    }

    public ShowProposalStatus status() {
        return status;
    }

    public ShowRequest showRequest() {
        return showRequest;
    }

    public List<Drone> drones() {
        return drones;
    }

    public int totalDrones() {
        return this.drones.size();
    }

    public Long id() {
        return this.id;
    }

    public List<SequenceOfFigures> sequencesOfFigures() {
        return sequencesOfFigures;
    }

    public String videoLink() {
        return videoLink;
    }

    public String feedback() {
        return feedback;
    }

    public String collaboratorName() {
        return collaboratorName;
    }

    public int insurance() {
        return insurance;
    }

    public void addVideoLink(String videoLink) {
        if (videoLink == null || videoLink.isBlank()) {
            throw new IllegalArgumentException("Video link cannot be null or blank");
        }
        this.videoLink = videoLink;
    }

    public void addFeedback(String feedback) {
        this.feedback = feedback;
    }

    public void modifieStatus(ShowProposalStatus newStatus) {
        if (newStatus == null) {
            throw new IllegalArgumentException("Status cannot be null");
        }
        this.status = newStatus;
    }

    @Override
    public boolean sameAs(Object other) {
        if (this == other) return true;
        if (!(other instanceof ShowProposal)) return false;
        ShowProposal that = (ShowProposal) other;
        return Objects.equals(date, that.date) &&
                Objects.equals(time, that.time) &&
                status == that.status &&
                Objects.equals(showRequest, that.showRequest) &&
                Objects.equals(drones, that.drones) &&
                Objects.equals(sequencesOfFigures, that.sequencesOfFigures);
    }

    @Override
    public Long identity() {
        return id;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ShowProposal that = (ShowProposal) o;
        return Objects.equals(date, that.date) &&
                Objects.equals(time, that.time) &&
                status == that.status &&
                Objects.equals(showRequest, that.showRequest) &&
                Objects.equals(drones, that.drones);
    }

    @Override
    public String toString() {
        return "Proposta em " + date + " às " + time + " (ID: " + id + ")";
    }

    @Override
    public int hashCode() {
        return Objects.hash(date, time, status, showRequest, drones);
    }
}