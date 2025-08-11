package org.acme.service;

import java.util.List;
import org.acme.entity.Buku;
import org.acme.repository.BukuRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException; // Gunakan exception untuk flow error

@ApplicationScoped
public class PerpustakaanService {

    @Inject
    BukuRepository bukuRepository;

    public List<Buku> getAllBuku() {
        return bukuRepository.listAll();
    }

    public Buku getBukuById(Long id) {
        return bukuRepository.findByIdOptional(id)
                .orElseThrow(() -> new NotFoundException("Buku dengan ID " + id + " tidak ditemukan"));
    }

    @Transactional
    public Buku createBuku(Buku buku) {
        bukuRepository.persist(buku);
        return buku;
    }

    @Transactional
    public Buku updateBuku(Long id, Buku dataUpdate) {
        Buku buku = getBukuById(id);

        buku.setJudul(dataUpdate.getJudul());
        buku.setPenulis(dataUpdate.getPenulis());
        buku.setTahunTerbit(dataUpdate.getTahunTerbit());

        return buku;
    }

    @Transactional
    public void deleteBuku(Long id) {
        Buku buku = getBukuById(id);
        bukuRepository.delete(buku);
    }
}