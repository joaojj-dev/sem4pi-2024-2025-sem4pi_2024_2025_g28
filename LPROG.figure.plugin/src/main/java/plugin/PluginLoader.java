package plugin;

import java.util.ArrayList;
import java.util.List;

public class PluginLoader {
    private final List<FigurePlugin> plugins = new ArrayList<>();

    public void registerPlugin(FigurePlugin plugin) {
        plugins.add(plugin);
    }

    public FigurePlugin getPluginByLanguage(String language) {
        return plugins.stream()
                .filter(plugin -> plugin.getLanguageName().equalsIgnoreCase(language))
                .findFirst()
                .orElse(null);
    }
}