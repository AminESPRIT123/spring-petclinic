package org.springframework.samples.petclinic.vet;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class VetSpecialtiesUnitTest {

    @Test
    void newVetHasNoSpecialties() {
        Vet vet = new Vet();

        assertEquals(0, vet.getNrOfSpecialties());
    }

    @Test
    void addingSpecialtyUpdatesVetSpecialties() {
        Vet vet = new Vet();
        Specialty specialty = new Specialty();
        specialty.setName("Surgery");

        vet.addSpecialty(specialty);

        assertEquals(1, vet.getNrOfSpecialties());
        assertTrue(vet.getSpecialties().contains(specialty));
    }
}
