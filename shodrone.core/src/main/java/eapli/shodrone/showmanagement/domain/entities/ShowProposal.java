package eapli.shodrone.showmanagement.domain.entities;

import eapli.framework.domain.model.AggregateRoot;
import eapli.shodrone.showmanagement.domain.valueObjects.Date;
import eapli.shodrone.showmanagement.domain.valueObjects.ShowProposalStatus;
import eapli.shodrone.showmanagement.domain.valueObjects.Time;
import jakarta.persistence.*;

import java.util.*;

@Entity
public class ShowProposal implements AggregateRoot<Long> {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @AttributeOverrides({
            @AttributeOverride(name = "day", column = @Column(name = "proposal_day")),
            @AttributeOverride(name = "month", column = @Column(name = "proposal_month")),
            @AttributeOverride(name = "year", column = @Column(name = "proposal_year"))
    })
    @Embedded
    private Date date;

    @AttributeOverrides({
            @AttributeOverride(name = "hour", column = @Column(name = "proposal_hour")),
            @AttributeOverride(name = "minute", column = @Column(name = "proposal_minute"))
    })
    @Embedded
    private Time time;

    @Enumerated(EnumType.STRING)
    private ShowProposalStatus status;

    @ManyToOne(optional = false)
    private ShowRequest showRequest;

    @Column(name = "total_drones")
    private int totalDrones;

    @OneToMany(mappedBy = "showProposal", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<SequenceOfFigures> sequencesOfFigures = new ArrayList<>();

    protected ShowProposal() {
    }

    public ShowProposal(Date date, Time time, ShowProposalStatus status, ShowRequest showRequest, int totalDrones) {
        if (date == null) throw new IllegalArgumentException("Date cannot be null");
        if (time == null) throw new IllegalArgumentException("Time cannot be null");
        if (status == null) throw new IllegalArgumentException("Status cannot be null");
        if (showRequest == null) throw new IllegalArgumentException("ShowRequest cannot be null");
        if (totalDrones <= 0) throw new IllegalArgumentException("Total drones must be greater than zero");

        this.date = date;
        this.time = time;
        this.status = status;
        this.showRequest = showRequest;
        this.totalDrones = totalDrones;
    }

    public void addSequenceOfFigures(SequenceOfFigures sequence) {
        if (sequence == null) throw new IllegalArgumentException("SequenceOfFigures cannot be null");
        sequencesOfFigures.add(sequence);
    }

    public Date date() {
        return date;
    }

    public Time time() {
        return time;
    }

    public ShowProposalStatus status() {
        return status;
    }

    public ShowRequest showRequest() {
        return showRequest;
    }

    public int totalDrones() {
        return totalDrones;
    }

    public List<SequenceOfFigures> sequencesOfFigures() {
        return sequencesOfFigures;
    }

    @Override
    public boolean sameAs(Object other) {
        if (this == other) return true;
        if (!(other instanceof ShowProposal)) return false;
        ShowProposal that = (ShowProposal) other;
        return totalDrones == that.totalDrones &&
                Objects.equals(date, that.date) &&
                Objects.equals(time, that.time) &&
                status == that.status &&
                Objects.equals(showRequest, that.showRequest) &&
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
                totalDrones == that.totalDrones;
    }

    @Override
    public int hashCode() {
        return Objects.hash(date, time, status, showRequest, totalDrones);
    }
}