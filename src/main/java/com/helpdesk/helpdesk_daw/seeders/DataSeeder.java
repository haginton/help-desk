package com.helpdesk.helpdesk_daw.seeders;

import com.helpdesk.helpdesk_daw.exception.NotFoundRoleException;
import com.helpdesk.helpdesk_daw.interfaces.Constants;
import com.helpdesk.helpdesk_daw.models.Comment;
import com.helpdesk.helpdesk_daw.models.Incident;
import com.helpdesk.helpdesk_daw.models.Role;
import com.helpdesk.helpdesk_daw.models.User;
import com.helpdesk.helpdesk_daw.repositories.CommentRepository;
import com.helpdesk.helpdesk_daw.repositories.IncidentRepository;
import com.helpdesk.helpdesk_daw.repositories.RoleRepository;
import com.helpdesk.helpdesk_daw.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Component
public class DataSeeder implements CommandLineRunner {

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private CommentRepository commentRepository;

    @Autowired
    private IncidentRepository incidentRepository;

    @Override
    public void run(String... args) throws Exception {
        System.out.println("..:: Inicio proceso sembradores ::..");

        seedRoles();
        seedUsers();
        seedCommentsCSV();

        System.out.println("..:: Finaliza proceso sembradores ::..");
    }

    private void seedRoles(){
        System.out.println("Inicio creacion roles");

        if (!roleRepository.existsByName(Constants.REVISOR)){
            Role roleRevisor = new Role(Constants.REVISOR);
            roleRepository.save(roleRevisor);
            System.out.println("Rol " + Constants.REVISOR + " creado correctamente");
        }else {
            System.out.println("Rol " + Constants.REVISOR + " ya existe");
        }

        if (!roleRepository.existsByName(Constants.SUPERVISOR)){
            Role roleSupervisor = new Role(Constants.SUPERVISOR);
            roleRepository.save(roleSupervisor);
            System.out.println("Rol " + Constants.SUPERVISOR + " creado correctamente");
        }else {
            System.out.println("Rol " + Constants.SUPERVISOR + " ya existe");
        }
    }

    private void seedUsers(){
        System.out.println("Inicio creacion usuarios");

        Role roleSupervisor = roleRepository.findByName(Constants.SUPERVISOR)
                .orElseThrow(() -> new NotFoundRoleException(Constants.SUPERVISOR));

        Role roleRevisor = roleRepository.findByName(Constants.REVISOR)
                .orElseThrow(() -> new NotFoundRoleException(Constants.REVISOR));

        //usuario supervisor1

        if (!userRepository.existsByEmail("supervisor1@helpdesk.com")){
            User supervisor1 = new User("supervisor1", "supervisor1@helpdesk.com", passwordEncoder.encode("Supervisor123!"));

            List<Role> rolesSupervisor1 = new ArrayList<>();
            rolesSupervisor1.add(roleSupervisor);
            supervisor1.setRoles(rolesSupervisor1);

            userRepository.save(supervisor1);
            System.out.println("Usuario supervisor1 creado correctamente");
        }else {
            System.out.println("Usuario supervisor1 ya existe");
        }

        //usuario revisor1

        if (!userRepository.existsByEmail("revisor1@helpdesk.com")){
            User revisor1 = new User("revisor1", "revisor1@helpdesk.com", passwordEncoder.encode("Revisor123!"));

            List<Role> rolesRevisor1 = new ArrayList<>();
            rolesRevisor1.add(roleRevisor);
            revisor1.setRoles(rolesRevisor1);

            userRepository.save(revisor1);
            System.out.println("Usuario revisor1 creado correctamente");
        }else {
            System.out.println("Usuario revisor1 ya existe");
        }

        //usuario revisor2

        if (!userRepository.existsByEmail("revisor2@helpdesk.com")){
            User revisor2 = new User("revisor2", "revisor2@helpdesk.com", passwordEncoder.encode("Revisor123!"));

            List<Role> rolesRevisor2 = new ArrayList<>();
            rolesRevisor2.add(roleRevisor);
            revisor2.setRoles(rolesRevisor2);

            userRepository.save(revisor2);
            System.out.println("Usuario revisor2 creado correctamente");
        }else {
            System.out.println("Usuario revisor2 ya existe");
        }
    }

    private void seedCommentsCSV(){
        System.out.println("Inicio creacion comentarios");

        ClassPathResource csvFile = new ClassPathResource("data/comments.csv");
        try(BufferedReader reader = new BufferedReader(
                new InputStreamReader(csvFile.getInputStream())
        )) {
            String line;
            boolean isFirstLine = true;
            int commentCount = 0;

            while ((line = reader.readLine()) != null){
                if(isFirstLine){
                    if (line.toLowerCase().contains("incident") ||
                            line.toLowerCase().contains("message") ||
                                line.toLowerCase().contains("author_email")) {
                        isFirstLine = false;
                        continue;
                    }
                }

                String[] data = line.split(";");

                if (data.length == 3){

                    try {
                        Integer incidentId = Integer.parseInt(data[0].trim());
                        String message = data[1].trim();
                        String authorEmail = data[2].trim();

                        Optional<Incident> incidentFound = incidentRepository.findById(incidentId);

                        if (incidentFound.isPresent()) {

                            boolean existComment = false;

                            for (Comment comment : commentRepository.findByIncidentId(incidentId)) {
                                if (comment.getMessage().equals(message) && comment.getAuthor().equals(authorEmail)) {
                                    existComment = true;
                                    break;
                                }
                            }

                            if (!existComment) {
                                Comment comment = new Comment(message, authorEmail, incidentFound.get());

                                commentRepository.save(comment);
                                commentCount++;
                                System.out.println("Comentario creado correctamente para la incidencia con id: " + incidentId);
                            } else {
                                System.out.println("Comentario exacto creado por el usuario " + authorEmail + " ya existe para la incidencia con id: " + incidentId);
                            }
                        } else {
                            System.out.println("Incidencia " + incidentId + " no existe, no se guarda comentario");
                        }
                    }catch (NumberFormatException ne){
                        System.out.println("Error leyendo el id del incidente " + data[0]);
                    }
                } else {
                    System.out.println("Revise archivo contiene menos o mas de 3 columnas: " + line);
                }
            }

            System.out.println("Comentarios creados: " + commentCount);
        } catch (IOException e) {
            System.out.println("Error leyendo archivo");
        }
    }
}
