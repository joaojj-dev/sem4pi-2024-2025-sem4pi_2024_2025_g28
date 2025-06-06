package plugin;

import java.util.ArrayList;
import java.util.List;

public class PluginLoader {
    private final List<ProposalPlugin> plugins = new ArrayList<>();

    public void registerPlugin(ProposalPlugin plugin) {
        plugins.add(plugin);
    }

    public ProposalPlugin getPluginByLanguage(String language) {
        return plugins.stream()
                .filter(plugin -> plugin.getLanguageName().equalsIgnoreCase(language))
                .findFirst()
                .orElse(null);
    }
}