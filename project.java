import java.util.Scanner;

class ProjectChecker {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter your project content: ");
        String project = input.nextLine();
        
        boolean isOriginal = checkOriginality(project);
        boolean isHumanWritten = checkHumanWritten(project);
        
        if (!isOriginal || !isHumanWritten) {
            System.out.println("REJECTED - Zero tolerance policy violated");
            System.out.println("Plagiarism or AI content detected");
        } else {
            System.out.println("ACCEPTED - Original human work verified");
        }
    }
    
    public static boolean checkOriginality(String content) {
        return content.length() > 0 && !content.contains("copied from");
    }
    
    public static boolean checkHumanWritten(String content) {
        return !content.contains("AI generated") && !content.contains("automatically created");
    }
}