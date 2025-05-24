package eapli.shodrone.showmanagement.domain.entities;

import eapli.shodrone.figuremanagement.domain.Figure;
import eapli.shodrone.showmanagement.domain.valueObjects.Sequence;
import jakarta.persistence.*;

import java.util.*;

@Entity
public class SequenceOfFigures {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Embedded
    private Sequence sequence;

    @ManyToOne(optional = false)
    private ShowProposal showProposal;

    @ManyToMany
    private List<Figure> figures = new ArrayList<>();

    protected SequenceOfFigures() {
    }

    public SequenceOfFigures(Sequence sequence, ShowProposal showProposal, List<Figure> figures) {
        if (sequence == null) throw new IllegalArgumentException("Sequence cannot be null");
        if (showProposal == null) throw new IllegalArgumentException("ShowProposal cannot be null");
        if (figures == null || figures.isEmpty()) throw new IllegalArgumentException("Figures cannot be null or empty");

        this.sequence = sequence;
        this.showProposal = showProposal;
        this.figures = new ArrayList<>(figures);
    }

    public Sequence sequence() {
        return sequence;
    }

    public ShowProposal showProposal() {
        return showProposal;
    }

    public List<Figure> figures() {
        return Collections.unmodifiableList(figures);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SequenceOfFigures that = (SequenceOfFigures) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}