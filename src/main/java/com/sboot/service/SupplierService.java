package com.sboot.service;

import com.sboot.entity.Supplier;
import com.sboot.entity.Supplier_Address;
import com.sboot.repository.SuppliersRepository;
import com.sboot.repository.SupplierAddressRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SupplierService {

    @Autowired
    private SuppliersRepository supplierRepository;

    @Autowired
    private SupplierAddressRepository supplierAddressRepository;

    // ---------------------------
    // ADD NEW SUPPLIER
    // ---------------------------
    public Supplier createSupplier(Supplier supplier) {

        // Duplicate check by supplier name
        if (supplierRepository.countByName(supplier.getSuppliersName()) > 0) {
            throw new RuntimeException("Supplier already exists");
        }

        // Save address
        Supplier_Address address = supplier.getSupplierAddress();
        if (address != null) {
            supplierAddressRepository.save(address);
        }

        return supplierRepository.save(supplier);
    }

    // ---------------------------
    // UPDATE SUPPLIER
    // ---------------------------
    public Supplier updateSupplier(Long supplierId, Supplier updatedData) {

        Supplier existing = supplierRepository.findById(supplierId)
                .orElseThrow(() -> new RuntimeException("Supplier not found"));

        // Update fields
        existing.setSuppliersName(updatedData.getSuppliersName());
        existing.setSuppliersPhone(updatedData.getSuppliersPhone());
        existing.setSuppliersEmail(updatedData.getSuppliersEmail());
        existing.setSuppliersContactPerson(updatedData.getSuppliersContactPerson());

        // Update address
        if (updatedData.getSupplierAddress() != null) {
            Supplier_Address newAddress = updatedData.getSupplierAddress();
            Supplier_Address savedAddress = supplierAddressRepository.save(newAddress);
            existing.setSupplierAddress(savedAddress);
        }

        return supplierRepository.save(existing);
    }

    // ---------------------------
    // DELETE SUPPLIER
    // ---------------------------
    public void deleteSupplier(Long supplierId) {

        Supplier existing = supplierRepository.findById(supplierId)
                .orElseThrow(() -> new RuntimeException("Supplier not found"));

        supplierRepository.delete(existing);
    }

    // ---------------------------
    // GET ALL SUPPLIERS
    // ---------------------------
    public List<Supplier> getAllSuppliers() {
        return supplierRepository.findAll();
    }
}
