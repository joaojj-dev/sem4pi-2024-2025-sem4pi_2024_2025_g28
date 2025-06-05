package eapli.shodrone.app.backoffice.console.presentation.showmanagement;

import eapli.framework.presentation.console.AbstractUI;
import eapli.shodrone.showmanagement.application.AddFigureToShowProposalController;
import eapli.shodrone.showmanagement.domain.entities.ShowProposal;
import eapli.shodrone.figuremanagement.domain.Figure;

import java.util.List;
import java.util.Scanner;

public class AddFigureToShowProposalUI extends AbstractUI {
    private final AddFigureToShowProposalController controller;

    public AddFigureToShowProposalUI(AddFigureToShowProposalController controller) {
        this.controller = controller;
    }

    @Override
    protected boolean doShow() {
        Scanner sc = new Scanner(System.in);

        // Listar propostas
        List<ShowProposal> proposals = controller.listShowProposals();
        if (proposals.isEmpty()) {
            System.out.println("Não existem propostas disponíveis.");
            return false;
        }
        System.out.println("Selecione uma proposta:");
        for (int i = 0; i < proposals.size(); i++) {
            System.out.printf("%d - %s%n", i + 1, proposals.get(i));
        }
        int proposalIdx = sc.nextInt() - 1;
        if (proposalIdx < 0 || proposalIdx >= proposals.size()) {
            System.out.println("Opção inválida.");
            return false;
        }
        ShowProposal selectedProposal = proposals.get(proposalIdx);

        // Listar figuras
        List<Figure> figures = controller.listFigures();
        if (figures.isEmpty()) {
            System.out.println("Não existem figuras disponíveis.");
            return false;
        }
        System.out.println("Selecione uma figura:");
        for (int i = 0; i < figures.size(); i++) {
            System.out.printf("%d - %s%n", i + 1, figures.get(i));
        }
        int figureIdx = sc.nextInt() - 1;
        if (figureIdx < 0 || figureIdx >= figures.size()) {
            System.out.println("Opção inválida.");
            return false;
        }
        Figure selectedFigure = figures.get(figureIdx);


        try {
            controller.addFigure(selectedProposal.id(), selectedFigure.id());
            System.out.println("Figura adicionada com sucesso!");
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
        return false;
    }

    @Override
    public String headline() {
        return "Adicionar Figura à Proposta de Espetáculo";
    }
}