package com.bsit.codegeneration.service;

import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;
import org.jdbi.v3.core.Jdbi;
import org.springframework.stereotype.Service;
import org.jdbi.v3.core.Handle;
import java.util.stream.Collectors;
import com.bsit.codegeneration.dao.AddressDao;
import com.bsit.codegeneration.record.Address;
import com.bsit.codegeneration.dao.StaffDao;
import com.bsit.codegeneration.record.Staff;
import com.bsit.codegeneration.dao.FilmDao;
import com.bsit.codegeneration.record.Film;
import com.bsit.codegeneration.dao.RentalDao;
import com.bsit.codegeneration.record.Rental;
import com.bsit.codegeneration.dao.ActorDao;
import com.bsit.codegeneration.record.Actor;
import com.bsit.codegeneration.dao.PaymentDao;
import com.bsit.codegeneration.record.Payment;
import com.bsit.codegeneration.dao.CategoryDao;
import com.bsit.codegeneration.record.Category;
import com.bsit.codegeneration.dao.CustomerDao;
import com.bsit.codegeneration.record.Customer;

@Service()
public class FilmManagementService {

    private final Jdbi jdbi;

    public FilmManagementService(Jdbi jdbi) {
        this.jdbi = jdbi;
    }

    public int createFilm(Film film) {
        return jdbi.inTransaction(Handle handle -> {
            FilmDao filmDao = handle.attach(FilmDao.class);
            return filmDao.insert(film);
        });
    }

    public Map<String, Object> getFilm(int filmId) {
        return this.getFilmDetails(filmId);
    }

    private Map<String, Object> getFilmDetails(int filmId) {
        return jdbi.withHandle(Handle handle -> {
            return this.buildFilmDetails(handle, filmId);
        });
    }

    private Map<String, Object> buildFilmDetails(Handle handle, int filmId) {
        AddressDao addressDao = handle.attach(AddressDao.class);
        StaffDao staffDao = handle.attach(StaffDao.class);
        FilmDao filmDao = handle.attach(FilmDao.class);
        RentalDao rentalDao = handle.attach(RentalDao.class);
        ActorDao actorDao = handle.attach(ActorDao.class);
        PaymentDao paymentDao = handle.attach(PaymentDao.class);
        CategoryDao categoryDao = handle.attach(CategoryDao.class);
        CustomerDao customerDao = handle.attach(CustomerDao.class);
        Film film = filmDao.findById(filmId);
        if (film == null)
            return null;
        Map<String, Object> result = new HashMap();
        result.put("filmID", film.getFilmID());
        List<Customer> customerList = customerDao.findByFilmId(film.getFilmID());
        result.put("customers", customerList);
        List<Staff> staffList = staffDao.findByFilmId(film.getFilmID());
        result.put("staffs", staffList);
        List<Rental> rentalList = rentalDao.findByFilmId(film.getFilmID());
        result.put("rentals", rentalList);
        List<Payment> paymentList = paymentDao.findByFilmId(film.getFilmID());
        result.put("payments", paymentList);
        return result;
    }

    public List<Map<String, Object>> getAllFilms() {
        return jdbi.withHandle(Handle handle -> {
            FilmDao filmDao = handle.attach(FilmDao.class);
            return filmDao.findAll().stream().map(Film film -> this.getFilm(film.getFilmID())).collect(Collectors.toList());
        });
    }

    public List<Map<String, Object>> getFilmsByCategory(int categoryId) {
        return jdbi.withHandle(Handle handle -> {
            FilmDao filmDao = handle.attach(FilmDao.class);
            return filmDao.findByCategoryId(categoryId).stream().map(Film film -> this.getFilm(film.getFilmID())).collect(Collectors.toList());
        });
    }

    public List<Map<String, Object>> getFilmsByFilm(int filmId) {
        return jdbi.withHandle(Handle handle -> {
            FilmDao filmDao = handle.attach(FilmDao.class);
            return filmDao.findByFilmId(filmId).stream().map(Film film -> this.getFilm(film.getFilmID())).collect(Collectors.toList());
        });
    }

    public List<Map<String, Object>> getFilmsByCity(int cityId) {
        return jdbi.withHandle(Handle handle -> {
            FilmDao filmDao = handle.attach(FilmDao.class);
            return filmDao.findByCityId(cityId).stream().map(Film film -> this.getFilm(film.getFilmID())).collect(Collectors.toList());
        });
    }

    public List<Map<String, Object>> getFilmsByCountry(int countryId) {
        return jdbi.withHandle(Handle handle -> {
            FilmDao filmDao = handle.attach(FilmDao.class);
            return filmDao.findByCountryId(countryId).stream().map(Film film -> this.getFilm(film.getFilmID())).collect(Collectors.toList());
        });
    }

    public List<Map<String, Object>> getFilmsByActor(int actorId) {
        return jdbi.withHandle(Handle handle -> {
            FilmDao filmDao = handle.attach(FilmDao.class);
            return filmDao.findByActorId(actorId).stream().map(Film film -> this.getFilm(film.getFilmID())).collect(Collectors.toList());
        });
    }

    public List<Map<String, Object>> getFilmsByAddress(int addressId) {
        return jdbi.withHandle(Handle handle -> {
            FilmDao filmDao = handle.attach(FilmDao.class);
            return filmDao.findByAddressId(addressId).stream().map(Film film -> this.getFilm(film.getFilmID())).collect(Collectors.toList());
        });
    }

    public List<Map<String, Object>> getFilmsByStore(int storeId) {
        return jdbi.withHandle(Handle handle -> {
            FilmDao filmDao = handle.attach(FilmDao.class);
            return filmDao.findByStoreId(storeId).stream().map(Film film -> this.getFilm(film.getFilmID())).collect(Collectors.toList());
        });
    }

    public List<Map<String, Object>> getFilmsByStaff(int staffId) {
        return jdbi.withHandle(Handle handle -> {
            FilmDao filmDao = handle.attach(FilmDao.class);
            return filmDao.findByStaffId(staffId).stream().map(Film film -> this.getFilm(film.getFilmID())).collect(Collectors.toList());
        });
    }

    public List<Map<String, Object>> getFilmsByLanguage(int languageId) {
        return jdbi.withHandle(Handle handle -> {
            FilmDao filmDao = handle.attach(FilmDao.class);
            return filmDao.findByLanguageId(languageId).stream().map(Film film -> this.getFilm(film.getFilmID())).collect(Collectors.toList());
        });
    }

    public List<Map<String, Object>> getFilmsByCustomer(int customerId) {
        return jdbi.withHandle(Handle handle -> {
            FilmDao filmDao = handle.attach(FilmDao.class);
            return filmDao.findByCustomerId(customerId).stream().map(Film film -> this.getFilm(film.getFilmID())).collect(Collectors.toList());
        });
    }

    public List<Map<String, Object>> getFilmsByInventory(int inventoryId) {
        return jdbi.withHandle(Handle handle -> {
            FilmDao filmDao = handle.attach(FilmDao.class);
            return filmDao.findByInventoryId(inventoryId).stream().map(Film film -> this.getFilm(film.getFilmID())).collect(Collectors.toList());
        });
    }

    public List<Map<String, Object>> getFilmsByRental(int rentalId) {
        return jdbi.withHandle(Handle handle -> {
            FilmDao filmDao = handle.attach(FilmDao.class);
            return filmDao.findByRentalId(rentalId).stream().map(Film film -> this.getFilm(film.getFilmID())).collect(Collectors.toList());
        });
    }

    public void updateFilm(int filmId, Film updatedFilm) {
        jdbi.useTransaction(Handle handle -> {
            FilmDao filmDao = handle.attach(FilmDao.class);
            Film existingFilm = filmDao.findById(filmId);
            if (existingFilm == null)
                throw new IllegalArgumentException("Film not found");
            updatedFilm.setFilmID(filmId);
            filmDao.update(updatedFilm);
        });
    }

    public void deleteFilm(int filmId) {
        jdbi.useTransaction(Handle handle -> {
            FilmDao filmDao = handle.attach(FilmDao.class);
            Film film = filmDao.findById(filmId);
            if (film == null)
                throw new IllegalArgumentException("Film not found");
            filmDao.deleteById(filmId);
        });
    }

    public void addStaffToFilm(int filmId, int staffId) {
        jdbi.useTransaction(Handle handle -> {
            StoreDao storeDao = handle.attach(StoreDao.class);
            storeDao.insert(filmId, staffId);
        });
    }

    public void removeStaffFromFilm(int filmId, int staffId) {
        jdbi.useTransaction(Handle handle -> {
            StoreDao storeDao = handle.attach(StoreDao.class);
            storeDao.delete(filmId, staffId);
        });
    }

    public void addAddressToFilm(int filmId, int addressId) {
        jdbi.useTransaction(Handle handle -> {
            StoreDao storeDao = handle.attach(StoreDao.class);
            storeDao.insert(filmId, addressId);
        });
    }

    public void removeAddressFromFilm(int filmId, int addressId) {
        jdbi.useTransaction(Handle handle -> {
            StoreDao storeDao = handle.attach(StoreDao.class);
            storeDao.delete(filmId, addressId);
        });
    }

    public void addCategoryToFilm(int filmId, int categoryId) {
        jdbi.useTransaction(Handle handle -> {
            FilmCategoryDao filmCategoryDao = handle.attach(FilmCategoryDao.class);
            filmCategoryDao.insert(filmId, categoryId);
        });
    }

    public void removeCategoryFromFilm(int filmId, int categoryId) {
        jdbi.useTransaction(Handle handle -> {
            FilmCategoryDao filmCategoryDao = handle.attach(FilmCategoryDao.class);
            filmCategoryDao.delete(filmId, categoryId);
        });
    }

    public void addActorToFilm(int filmId, int actorId) {
        jdbi.useTransaction(Handle handle -> {
            FilmActorDao filmActorDao = handle.attach(FilmActorDao.class);
            filmActorDao.insert(filmId, actorId);
        });
    }

    public void removeActorFromFilm(int filmId, int actorId) {
        jdbi.useTransaction(Handle handle -> {
            FilmActorDao filmActorDao = handle.attach(FilmActorDao.class);
            filmActorDao.delete(filmId, actorId);
        });
    }

    public void addFilmToFilm(int filmId, int filmId) {
        jdbi.useTransaction(Handle handle -> {
            FilmActorDao filmActorDao = handle.attach(FilmActorDao.class);
            filmActorDao.insert(filmId, filmId);
        });
    }

    public void removeFilmFromFilm(int filmId, int filmId) {
        jdbi.useTransaction(Handle handle -> {
            FilmActorDao filmActorDao = handle.attach(FilmActorDao.class);
            filmActorDao.delete(filmId, filmId);
        });
    }
}
