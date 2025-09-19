package com.Rishabh.Repository;

import com.Rishabh.Entity.Store;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StoreRepo extends JpaRepository<Store , Long> {
    Store findByStoreAdmin_Id(Long adminId);
}
