package com.edwinbaquiax.practicaJPA;

import com.edwinbaquiax.practicaJPA.repositories.BookRepository;
import com.edwinbaquiax.practicaJPA.repositories.UsuariosRepository;
import com.edwinbaquiax.practicaJPA.services.Frame1;
import com.edwinbaquiax.practicaJPA.services.Login;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

@SpringBootApplication
public class PracticaJpaApplication {

	public static void main(String[] args) {
            System.setProperty("java.awt.headless", "false");
		 ApplicationContext context = SpringApplication.run( PracticaJpaApplication.class);
                
                SwingUtilities.invokeLater(()->{
                   
                    
                    BookRepository bookRepository = context.getBean(BookRepository.class);
                    UsuariosRepository usuariosRepository = context.getBean(UsuariosRepository.class);
                    JFrame frame = new Frame1(bookRepository);
                    new Login(usuariosRepository,frame).setVisible(true);
                });
	}

}
