package dk.via.cuttingservice.service;

import dk.via.cuttingservice.model.Part;
import dk.via.cuttingservice.model.PartType;
import dk.via.cuttingservice.repository.PartRepository;
import dk.via.cuttingservice.repository.PartTypeRepository;
import dk.via.cuttingservice.repository.TrayRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CuttingService {

    private final PartRepository partRepository;
    private final PartTypeRepository partTypeRepository;
    private final TrayRepository trayRepository;


    public CuttingService(PartRepository partRepository, PartTypeRepository partTypeRepository, TrayRepository trayRepository) {
        this.partRepository = partRepository;
        this.partTypeRepository = partTypeRepository;
        this.trayRepository = trayRepository;
    }

    public Part cutPart(String regNo, String partType, double weight, String trayCode) {
        if (weight <= 0) {
            throw new IllegalArgumentException("Weight must be greater than 0");
        }
        Optional<PartType> type = partTypeRepository.findPartTypeByNameIgnoreCase(trayRepository.());
        if () {
        }
        return cutPart();
    }


}
