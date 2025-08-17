package inheritance;

public class HybridInheritance {
    public static void main(String[] args) {

    }
}

class Students {
    public void introduce() {
        System.out.println("I am a person.");
    }
}

class AssistantProfessor extends Students {
    public void teach() {
        System.out.println("I am teaching students.");
    }
}

interface Researcher {
    void doResearch();
}

class Professor extends AssistantProfessor implements Researcher {
    public void doResearch() {
        System.out.println("I am conducting academic research.");
    }

    public void publishPaper() {
        System.out.println("I am publishing cs research paper.");
    }
}



