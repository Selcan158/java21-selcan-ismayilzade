package az.developia.SelcanCarProject.config;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Profile("prod")
@Component
public class MyVarsProd implements MyVars {
    @Override
    public String getFileLocation() {
        return "/root/cars/prod";
    }
}
