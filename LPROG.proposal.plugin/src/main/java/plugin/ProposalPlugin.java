package plugin;

public interface ProposalPlugin {
    String getLanguageName();
    boolean validateProgram(String program);
}