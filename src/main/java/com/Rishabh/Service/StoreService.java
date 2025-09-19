package com.Rishabh.Service;

import com.Rishabh.Entity.Store;
import com.Rishabh.Entity.User;
import com.Rishabh.Payloads.dto.StoreDto;
import com.Rishabh.domain.StoreStatus;
import com.Rishabh.exception.UserException;

import java.util.List;

public interface StoreService {
    StoreDto createStore(StoreDto storeDto , User user);
    StoreDto getStoreById(Long id) throws UserException;
    List<StoreDto> getAllStore();
    Store getStoreByAdmin() throws UserException;
    StoreDto updateStore( Long id , StoreDto storeDto ) throws UserException;
    void deleteStore(Long id) throws UserException;
    StoreDto getStoreByEmployee() throws UserException;

    StoreDto moderateStore(Long id , StoreStatus status) throws UserException;

}
