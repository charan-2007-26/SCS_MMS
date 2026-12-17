package com.example.SCS_MMS.Service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.example.SCS_MMS.DAO.MaintananceDAO;
import com.example.SCS_MMS.Model.Maintanance_UpdatesEntity;

@Service
@Transactional(readOnly = true)
public class Maintanance_updatesService {
    final private MaintananceDAO maintananceDao;

    public Maintanance_updatesService(MaintananceDAO maintananceDao) {
        this.maintananceDao = maintananceDao;
    }

    @Transactional
    public Maintanance_UpdatesEntity create(Maintanance_UpdatesEntity update) {
        update.setUpdateId(null);
        if (update.getUpdatedAt() == null) {
            update.setUpdatedAt(LocalDateTime.now());
        }
        return maintananceDao.save(update);
    }

    public List<Maintanance_UpdatesEntity> findAll() {
        return maintananceDao.findAll();
    }

    public Maintanance_UpdatesEntity findById(Long id) {
        return maintananceDao.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Maintenance update not found"));
    }

    @Transactional
    public Maintanance_UpdatesEntity update(Long id, Maintanance_UpdatesEntity update) {
        Maintanance_UpdatesEntity existing = findById(id);
        update.setUpdateId(id);
        if (update.getUpdatedAt() == null) {
            update.setUpdatedAt(existing.getUpdatedAt());
        }
        return maintananceDao.save(update);
    }

    @Transactional
    public void delete(Long id) {
        findById(id);
        maintananceDao.deleteById(id);
    }

    public List<Maintanance_UpdatesEntity> findByRequestId(Long requestId) {
        return maintananceDao.findByRequestId(requestId);
    }
}
