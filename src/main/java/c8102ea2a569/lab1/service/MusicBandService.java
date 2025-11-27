package c8102ea2a569.lab1.service;

import c8102ea2a569.lab1.dto.MusicBandDTO;
import c8102ea2a569.lab1.model.MusicBand;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class MusicBandService {
    private final List<MusicBand> bands = new ArrayList<>();
    public MusicBand createMusicBand(MusicBandDTO dto) {

        MusicBand band = new MusicBand();
        band.setId(bands.size() + 1);
        band.setName(dto.getName());
        band.setCoordinates(dto.getCoordinates());
        band.setCreationDate(new Date());
        band.setNumberOfParticipants(dto.getNumberOfParticipants());
        band.setAlbumsCount(dto.getAlbumsCount());
        band.setGenre(dto.getGenre());
        band.setStudio(dto.getStudio());
        bands.add(band);
        return band;
    }

    public Optional<MusicBand> getMusicBandById(Integer id) {
        return bands.stream()
                .filter(b -> b.getId().equals(id))
                .findFirst();
    }


    public Optional<MusicBand> updateMusicBand(Integer id, MusicBandDTO dto) {
        return getMusicBandById(id).map(band -> {
            band.setName(dto.getName());
            band.setCoordinates(dto.getCoordinates());
            band.setNumberOfParticipants(dto.getNumberOfParticipants());
            band.setAlbumsCount(dto.getAlbumsCount());
            band.setGenre(dto.getGenre());
            band.setStudio(dto.getStudio());
            return band;
        });
    }


    public void deleteMusicBand(Integer id) {
        bands.removeIf(b -> b.getId().equals(id));
    }

    public List<MusicBand> getAllMusicBands(String sortBy, String filterBy, Integer page, Integer size) {
        return new ArrayList<>();
    }

    public double getAverageAlbumsCount() {
        return 0.0;
    }

    public Optional<MusicBand> getMusicBandWithMaxCreationDate() {
//        return bands.stream()
//                .max(Comparator.comparing(MusicBand::getCreationDate));
        return Optional.empty();
    }

    public List<MusicBand> getMusicBandsByNameSubstring(String substring) {
        return new ArrayList<>();
    }

    public void removeParticipant(Integer bandId) {
        getMusicBandById(bandId).ifPresent(b -> b.setNumberOfParticipants(b.getNumberOfParticipants() - 1));
    }

    public void rewardBand(Integer bandId, String genre) {}
}
