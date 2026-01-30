package com.example.controller;

import com.example.dto.AccountDTO;
import com.example.entity.AccountEntity;
import com.example.repository.AccountRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("account")
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
public class AccountController {
    AccountRepository accountRepository;
    ModelMapper modelMapper;

    @GetMapping
    public ResponseEntity<?> getAll() {
        List<AccountEntity> accountEntities = accountRepository.findAll();
        List<AccountDTO> accountDTOS = modelMapper.map(accountEntities, new TypeToken<List<AccountDTO>>(){}.getType());
        return ResponseEntity.ok(accountDTOS);
    }

    @GetMapping("{id}")
    public ResponseEntity<?> getById(@PathVariable int id) {
        Optional<AccountEntity> optionalAccountEntity = accountRepository.findById(id);
        if (optionalAccountEntity.isEmpty()) {
            return new ResponseEntity<>("Not found account with id: " + id, HttpStatus.BAD_REQUEST);
        }

        AccountEntity accountEntity = optionalAccountEntity.get();
        AccountDTO accountDTO = modelMapper.map(accountEntity, AccountDTO.class);

        return ResponseEntity.ok(accountDTO);
    }
}
