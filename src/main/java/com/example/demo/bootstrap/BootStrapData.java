package com.example.demo.bootstrap;

import com.example.demo.domain.InhousePart;
import com.example.demo.domain.OutsourcedPart;
import com.example.demo.domain.Part;
import com.example.demo.domain.Product;
import com.example.demo.repositories.InhousePartRepository;
import com.example.demo.repositories.OutsourcedPartRepository;
import com.example.demo.repositories.PartRepository;
import com.example.demo.repositories.ProductRepository;
import com.example.demo.service.OutsourcedPartService;
import com.example.demo.service.OutsourcedPartServiceImpl;
import com.example.demo.service.ProductService;
import com.example.demo.service.ProductServiceImpl;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 *
 *
 *
 *
 */
@Component
public class BootStrapData implements CommandLineRunner {

    private final PartRepository partRepository;
    private final ProductRepository productRepository;
    private final InhousePartRepository inhousePartRepository;
    private final OutsourcedPartRepository outsourcedPartRepository;


    public BootStrapData(PartRepository partRepository, ProductRepository productRepository, InhousePartRepository inhousePartRepository, OutsourcedPartRepository outsourcedPartRepository) {
        this.partRepository = partRepository;
        this.productRepository = productRepository;
        this.inhousePartRepository = inhousePartRepository;
        this.outsourcedPartRepository = outsourcedPartRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (inhousePartRepository.count() == 0) {
            List<InhousePart> inhouseParts = (List<InhousePart>) inhousePartRepository.findAll();

            InhousePart ip1 = new InhousePart();
            ip1.setId(901);
            ip1.setName("mango");
            ip1.setPrice(4.00);
            ip1.setInv(20);
            ip1.setMinInv(1);
            ip1.setMaxInv(100);
            inhousePartRepository.save(ip1);
            InhousePart thePart = null;
            inhouseParts = (List<InhousePart>) inhousePartRepository.findAll();
            for (InhousePart part : inhouseParts) {
                if (part.getName().equals("mango")) thePart = part;
            }

            InhousePart ip2 = new InhousePart();
            ip2.setId(905);
            ip2.setName("strawberry");
            ip2.setPrice(3.00);
            ip2.setInv(20);
            ip2.setMinInv(1);
            ip2.setMaxInv(100);
            inhousePartRepository.save(ip2);
            thePart = null;
            inhouseParts = (List<InhousePart>) inhousePartRepository.findAll();
            for (InhousePart part : inhouseParts) {
                if (part.getName().equals("strawberry")) thePart = part;
            }


            inhouseParts = (List<InhousePart>) inhousePartRepository.findAll();
            for (InhousePart part : inhouseParts) {
                System.out.println(part.getName() + " " + part.getId());
            }
        }

        if (outsourcedPartRepository.count() == 0) {
            List<OutsourcedPart> outsourcedParts = (List<OutsourcedPart>) outsourcedPartRepository.findAll();

            OutsourcedPart op1 = new OutsourcedPart();
            op1.setCompanyName("Foodistribute");
            op1.setName("chocolate");
            op1.setInv(20);
            op1.setPrice(10.00);
            op1.setId(700);
            op1.setMinInv(1);
            op1.setMaxInv(100);
            outsourcedPartRepository.save(op1);
            OutsourcedPart theOutPart = null;
            outsourcedParts = (List<OutsourcedPart>) outsourcedPartRepository.findAll();
            for (OutsourcedPart part : outsourcedParts) {
                if (part.getName().equals("chocolate")) theOutPart = part;
            }

            System.out.println(theOutPart.getCompanyName());

            OutsourcedPart op2 = new OutsourcedPart();
            op2.setCompanyName("Bubble Tea Australia");
            op2.setName("tapioca pearls");
            op2.setInv(100);
            op2.setPrice(15.00);
            op2.setId(705);
            op2.setMinInv(1);
            op2.setMaxInv(100);
            outsourcedPartRepository.save(op2);
            theOutPart = null;
            outsourcedParts = (List<OutsourcedPart>) outsourcedPartRepository.findAll();
            for (OutsourcedPart part : outsourcedParts) {
                if (part.getName().equals("tapioca pearls")) theOutPart = part;
            }

            System.out.println(theOutPart.getCompanyName());

            OutsourcedPart op3 = new OutsourcedPart();
            op3.setCompanyName("Nabisco");
            op3.setName("oreo");
            op3.setInv(50);
            op3.setPrice(3.50);
            op3.setId(710);
            op3.setMinInv(1);
            op3.setMaxInv(100);
            outsourcedPartRepository.save(op3);
            theOutPart = null;
            outsourcedParts = (List<OutsourcedPart>) outsourcedPartRepository.findAll();
            for (OutsourcedPart part : outsourcedParts) {
                if (part.getName().equals("oreo")) theOutPart = part;
            }

            System.out.println(theOutPart.getCompanyName());

            outsourcedParts = (List<OutsourcedPart>) outsourcedPartRepository.findAll();
            for (OutsourcedPart part : outsourcedParts) {
                System.out.println(part.getName() + " " + part.getCompanyName());
            }
        }


        Product personal_set= new Product("Personal Set",10.00,5);
        Product giant_set= new Product("Giant Set",25.00,8);
        Product christmas_set= new Product("Christmas Set",50.00,6);
        Product birthday_set= new Product("Birthday Set",45.00,4);
        Product valentines_set= new Product("Valentine's Day Set",50.00,7);

        if (productRepository.count() == 0) {
            productRepository.save(personal_set);
            productRepository.save(giant_set);
            productRepository.save(christmas_set);
            productRepository.save(birthday_set);
            productRepository.save(valentines_set);
        }

        System.out.println("Started in Bootstrap");
        System.out.println("Number of Products"+productRepository.count());
        System.out.println(productRepository.findAll());
        System.out.println("Number of Parts"+partRepository.count());
        System.out.println(partRepository.findAll());

    }
}