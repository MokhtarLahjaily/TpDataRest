package ma.lahjaily.springdatatp1;


import ma.lahjaily.springdatatp1.Etudiant.Etudiant;
import ma.lahjaily.springdatatp1.enums.Genre;
import ma.lahjaily.springdatatp1.repository.EtudiantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringDataTp1Application implements CommandLineRunner {


    private EtudiantRepository etudiantRepository;

    public SpringDataTp1Application(EtudiantRepository etudiantRepository) {
        this.etudiantRepository = etudiantRepository;
    }

    public static void main(String[] args) {
        SpringApplication.run(SpringDataTp1Application.class, args);
    }

    @Override
    public void run(String... args) {
        Etudiant et1 = Etudiant.builder()
                .nom("Adnani")
                .prenom("Morad")
                .genre(Genre.Homme)
                .build();

        Etudiant et2 = Etudiant.builder()
                .nom("Bennani")
                .prenom("Sara")
                .genre(Genre.Femme)
                .build();

        etudiantRepository.save(et1);
        etudiantRepository.save(et2);
    }
}
