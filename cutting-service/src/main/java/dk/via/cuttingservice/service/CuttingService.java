package dk.via.cuttingservice.service;

import dk.via.cuttingservice.model.Part;
import dk.via.cuttingservice.model.PartType;
import dk.via.cuttingservice.model.Tray;
import dk.via.cuttingservice.repository.PartRepository;
import dk.via.cuttingservice.repository.PartTypeRepository;
import dk.via.cuttingservice.repository.TrayRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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

    @Transactional
    public Part cutPart(String regNo, String partType, double weight, String trayCode) {
        if (weight <= 0) {
            throw new IllegalArgumentException("Weight must be greater than 0");
        }

        PartType type = partTypeRepository.findPartTypeByNameIgnoreCase(partType)
                .orElseThrow(() -> new IllegalArgumentException("Unknown part type: " + partType));
        Tray tray = trayRepository.findTrayByTrayCodeIgnoreCase(trayCode)
                .orElseThrow(() -> new IllegalArgumentException("No tray found for '" + trayCode + "'."));

        boolean correctTray = type.getPartTypeId() == tray.getPartType().getPartTypeId();
        if (!correctTray) {
            throw new IllegalArgumentException("This type cannot go onto this tray!");
        }

        tray.addWeight(weight);

        Part cut = new Part(regNo, type, weight, tray);

        return partRepository.save(cut);
    }


}
