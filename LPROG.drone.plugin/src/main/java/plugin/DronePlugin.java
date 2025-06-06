package plugin;

public interface DronePlugin {
    String getLanguageName();
    boolean validateProgram(String program);
}