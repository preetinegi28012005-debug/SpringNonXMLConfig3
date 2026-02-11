package com.jsp;

import com.jsp.config.Config;
import com.jsp.model.Vehicle;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {
    public static void main(String[] args) {

        ConfigurableApplicationContext context =
                new AnnotationConfigApplicationContext(Config.class);

        Vehicle vehicle = context.getBean(Vehicle.class);

        System.out.println(vehicle);
        System.out.println(vehicle.getVehicleId());
        System.out.println(vehicle.getVehicleName());

        context.close();
        System.out.println("Container Closed");
    }
}
