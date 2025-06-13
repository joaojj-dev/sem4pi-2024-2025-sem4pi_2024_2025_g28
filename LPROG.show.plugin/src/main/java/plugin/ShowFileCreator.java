package plugin;

import java.util.Map;

public class ShowFileCreator {
    public String showId;
    public Map<String, String> allFiguresMap;

    public ShowFileCreator(String showId, Map<String, String> allFiguresMap) {
        this.showId = showId;
        this.allFiguresMap = allFiguresMap;
    }

    public String createShowFile() {
        StringBuilder showFile = new StringBuilder();

        int figureCount = 0;

        showFile.append("Show ID: ").append(showId).append(";\n\n");

        for (Map.Entry<String, String> entry : allFiguresMap.entrySet()) {
            figureCount++;
            String figureID = entry.getKey();
            String figureDSL = entry.getValue();

            showFile.append("Figure ").append(figureCount).append(" - ").append(figureID).append(";\n\n");
            showFile.append(figureDSL).append("\n\n");
        }
        System.out.println(showFile);
        return showFile.toString();
    }

}
