package plugin;

import java.util.ArrayList;
import java.util.List;

public class PluginLoader {
    private final List<DronePlugin> plugins = new ArrayList<>();

    public void registerPlugin(DronePlugin plugin) {
        plugins.add(plugin);
    }

    public DronePlugin getPluginByLanguage(String language) {
        return plugins.stream()
                .filter(plugin -> plugin.getLanguageName().equalsIgnoreCase(language))
                .findFirst()
                .orElse(null);
    }
}