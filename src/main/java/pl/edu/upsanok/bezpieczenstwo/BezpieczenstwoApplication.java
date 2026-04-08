package pl.edu.upsanok.bezpieczenstwo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.ulisesbocchio.jasyptspringboot.annotation.EnableEncryptableProperties;

@EnableEncryptableProperties
@SpringBootApplication
public class BezpieczenstwoApplication {

	public static void main(String[] args) {
		SpringApplication.run(BezpieczenstwoApplication.class, args);
	}

}
