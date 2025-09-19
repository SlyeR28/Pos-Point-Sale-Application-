package com.Rishabh.Service.impl;

import com.Rishabh.Entity.Store;
import com.Rishabh.Entity.StoreContact;
import com.Rishabh.Entity.User;
import com.Rishabh.Payloads.dto.StoreDto;
import com.Rishabh.Repository.StoreRepo;
import com.Rishabh.Service.StoreService;
import com.Rishabh.Service.UserService;
import com.Rishabh.domain.StoreStatus;
import com.Rishabh.exception.UserException;
import com.Rishabh.mapper.StoreMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StoreServiceImpl  implements StoreService {

    private final StoreRepo storeRepo;
    private final UserService userService;

    @Override
    public StoreDto createStore(StoreDto storeDto, User user) {
        Store store = StoreMapper.toEntity(storeDto, user);
        return StoreMapper.toDto(this.storeRepo.save(store));
    }

    @Override
    public StoreDto getStoreById(Long id) throws UserException {
     Store store = this.storeRepo.findById(id).
             orElseThrow(() -> new UserException("user not found by this id "));
        return StoreMapper.toDto(store);
    }

    @Override
    public List<StoreDto> getAllStore() {
        List<Store> all = this.storeRepo.findAll();
        return all.stream()
                .map(StoreMapper::toDto)
                .collect(Collectors.toList());
    }


    @Override
    public Store getStoreByAdmin() throws UserException {
        User admin = this.userService.getCurrentUser();
        return this.storeRepo.findByStoreAdmin_Id(admin.getId());
    }

    @Override
    public StoreDto updateStore(Long id, StoreDto storeDto) throws UserException {
       User currentUser = this.userService.getCurrentUser();
       Store existing = this.storeRepo.findByStoreAdmin_Id(currentUser.getId());

       if(existing == null){
           throw new UserException("Store not found");
       }
       existing.setBrand(storeDto.getBrand());
       existing.setDescription(storeDto.getDescription());

       if(storeDto.getStoreType() != null){
           existing.setStoreType(storeDto.getStoreType());
       }
        if(storeDto.getContact() != null){
            StoreContact contact = StoreContact.builder()
                    .address(storeDto.getContact().getAddress())
                    .phone(storeDto.getContact().getPhone())
                    .email(storeDto.getContact().getEmail())
                    .build();
            existing.setContact(contact);
        }
        Store updated = this.storeRepo.save(existing);
        return StoreMapper.toDto(updated);
    }

    @Override
    public void deleteStore(Long id) throws UserException {
      Store store = getStoreByAdmin();
      this.storeRepo.delete(store);
    }

    @Override
    public StoreDto getStoreByEmployee() throws UserException {
        User currentUser = this.userService.getCurrentUser();
        if(currentUser == null){
            throw  new UserException("you don't have the permission to access thi store");
        }
        return StoreMapper.toDto(currentUser.getStore());
    }

    @Override
    public StoreDto moderateStore(Long id, StoreStatus status) throws UserException {
        Store store = this.storeRepo.findById(id).orElseThrow(() -> new UserException("Store not found by this id"));
        store.setStatus(status);
        Store updatedstore = this.storeRepo.save(store);
        return StoreMapper.toDto(updatedstore);
    }
}
