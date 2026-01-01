package com.anilit.resource;

import com.anilit.entity.AadharEntity;
import com.anilit.entity.CitizenEntity;
import com.anilit.repository.AadharRepository;
import com.anilit.repository.CitizenRepository;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/")
public class CitizenResource {

    @Inject
    CitizenRepository citizenRepository;

    @Inject
    AadharRepository aadharRepository;

    @GET
    @Path("save")
    @Transactional
    public Response saveCitizen(){
        /*CitizenEntity citizen = new CitizenEntity();
        citizen.setGender("F");
        citizen.setName("VARSHA");*/



        // Find the citizen object from DB whom we want to assign this aadhar
        //CitizenEntity citizen = citizenRepository.findById(1L);
/*
        AadharEntity aadhar = new AadharEntity();
        aadhar.setAadharNumber(1113L);
        aadhar.setCompany("UIDAI");
        aadhar.setCitizen(citizen);

        citizenRepository.persist(citizen);
        aadharRepository.persist(aadhar);*/

//        CitizenEntity citizen = citizenRepository.findById(1L);
//        return Response.ok(citizen).build();






        CitizenEntity citizen = new CitizenEntity();
        citizen.setGender("F");
        citizen.setName("joyal");

        AadharEntity aadhar = new AadharEntity();
        aadhar.setAadharNumber(1113L);
        aadhar.setCompany("UIDAI");
        aadhar.setCitizen(citizen);

        citizen.setAadhar(aadhar);

        citizenRepository.persist(citizen);

        return Response.ok("Saved").build();







    }


}
