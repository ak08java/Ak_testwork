package com.sahoo.mytestwork.onetoone.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.sahoo.mytestwork.oneone.dto.SerchemailpriceDto;
import com.sahoo.mytestwork.onetoone.entity.User;

public interface UsersRepository extends JpaRepository<User, Long> {
	List<User> findAllByOrderByUsernameDesc();
	/*
	 * @Query("SELECT new com.ensat.dto.onetoone.SerchemailpriceDto( " +
	 * "u.userId, u.username, u.email, u.dob, " +
	 * "b.bookId, b.publishedYear, b.startDate, b.endDate, b.price) " +
	 * "FROM User u " + "JOIN u.bookOneToOne b " +
	 * "WHERE (:email IS NULL OR u.email LIKE CONCAT('%', :email, '%')) " +
	 * "AND (:publishedYear IS NULL OR FUNCTION('YEAR', b.publishedYear) = :publishedYear)"
	 * ) List<SerchemailpriceDto> searchByEmailAndPublishedYear(@Param("email")
	 * String email,
	 * 
	 * @Param("publishedYear") LocalDate publishedYear);
	 */

	// List<User> findByStatus(String status);
	List<User> findByStatus(String status, Sort sort);

	@Query("SELECT u.userId, u.username, u.email, u.dob, b.bookId, b.publishedYear, b.startDate, b.endDate, b.price FROM User u JOIN u.bookOneToOne b "
			+ "Where (:username IS NULL OR u.username LIKE %:username%)  "
			+ "AND (:startDate IS NULL OR b.startDate = :startDate)"
			+ " AND (:endDate IS NULL OR b.endDate = :endDate)")

	List<Object[]> findByUserWithBookuserNametartendDate(@Param("username") String userName,
			@Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);

	@Query("SELECT u.userId, u.username, u.email, u.dob, b.bookId, b.publishedYear, b.startDate, b.endDate, b.price FROM User u JOIN u.bookOneToOne b "
			+ "WHERE (:dob IS NULL OR u.dob = :dob) "
			+ "AND (:publishedYear IS NULL OR b.publishedYear = :publishedYear) "
			+ "AND (:price IS NULL OR b.price = :price)")
	List<Object[]> findUsersWithBookByDobAndPublisherYearAndPrice(@Param("dob") LocalDate dob,
			@Param("publishedYear") LocalDate publishedYear, @Param("price") Double price);

	@Query("SELECT u.userId, u.username, u.email, u.dob, b.bookId, b.publishedYear, b.startDate, b.endDate, b.price FROM User u JOIN u.bookOneToOne b "
			+ " WHERE (:title IS NULL OR b.title LIKE CONCAT('%', :title, '%')) "
			+ " AND (:startDate IS NULL OR b.startDate = :startDate)"
			+ " AND (:endDate IS NULL OR b.endDate = :endDate) ")
	List<Object[]> findByTitlestartendDate(@Param("title") String title, @Param("startDate") LocalDate startDate,
			@Param("endDate") LocalDate endDate);

	@Query("SELECT u.userId, u.username, u.email, u.dob, b.bookId, b.publishedYear,  b.startDate, b.endDate, b.price  From User u JOIN u.bookOneToOne b WHERE (:author IS NULL OR b.author LIKE CONCAT('%', :author, '%')) AND  (:startDate IS NULL OR b.startDate = :startDate) AND (:endDate IS NULL OR b.endDate = :endDate)")

	List<Object[]> findByauthorStartendDate(@Param("author") String author, @Param("startDate") LocalDate startDate,
			@Param("endDate") LocalDate endDate);

	@Query("SELECT u.userId, u.username, u.email, u.dob, "
			+ "b.bookId, b.publishedYear, b.startDate, b.endDate, b.price " + "FROM User u JOIN u.bookOneToOne b "
			+ "WHERE (:minPrice IS NULL OR b.price >= :minPrice) " + "AND (:maxPrice IS NULL OR b.price <= :maxPrice) "
			+ "AND (:startDate IS NULL OR b.startDate = :startDate) "
			+ "AND (:endDate IS NULL OR b.endDate = :endDate)")
	List<Object[]> findByPriceAndDateRange(@Param("minPrice") Double minPrice, @Param("maxPrice") Double maxPrice,
			@Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);

	@Query("SELECT u.userId, u.username, u.email, u.dob, b.bookId, b.publishedYear, b.startDate, b.endDate, b.price  FROM User u JOIN u.bookOneToOne b WHERE (:minPrice IS NULL OR b.price >= :minPrice) AND (:maxPrice IS NULL OR b.price <= :maxPrice) AND (:startDate IS NULL OR b.startDate = :startDate) AND (:endDate IS NULL OR b.endDate = :endDate)")
	List<Object[]> findByPriceAndDateRange(@Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate,
			@Param("minPrice") Double minPrice, @Param("maxPrice") Double maxPrice);

	@Query("SELECT u.userId, u.username, u.email, u.dob, "
			+ "b.bookId, b.publishedYear, b.startDate, b.endDate, b.price " + "FROM User u JOIN u.bookOneToOne b "
			+ "WHERE (:publishedstartYear IS NULL OR b.publishedYear >= :publishedstartYear) "
			+ "AND (:publishedendYear IS NULL OR b.publishedYear <= :publishedendYear) "
			+ "AND (:startDate IS NULL OR b.startDate = :startDate) "
			+ "AND (:endDate IS NULL OR b.endDate = :endDate)")
	List<Object[]> FindBystartenddatepublishedYearrang(@Param("publishedstartYear") LocalDate publishedstartYear,
			@Param("publishedendYear") LocalDate publishedendYear, @Param("startDate") LocalDate startDate,
			@Param("endDate") LocalDate endDate);

	@Query("SELECT u.userI"
			+ "d, u.username, u.email, u.dob, b.bookId, b.publishedYear, b.startDate, b.endDate, b.price FROM User u JOIN u.bookOneToOne b "
			+ " WHERE (:title IS NULL OR b.title LIKE CONCAT('%', :title, '%')) "
			+ "AND (:publishedstartYear IS NULL OR b.publishedYear >= :publishedstartYear) "
			+ "AND (:publishedendYear IS NULL OR b.publishedYear <= :publishedendYear) ")
	List<Object[]> findByTitlesPublishedYearRange(@Param("title") String title,
			@Param("publishedstartYear") LocalDate publishedstartYear,
			@Param("publishedendYear") LocalDate publishedendYear);

	//using user book profile address
	@Query("SELECT u.userId, u.username, u.email, " + "b.startDate, b.endDate, b.bookId, b.price, b.publishedYear, "
			+ "p.profileId, a.city, a.addressId, a.postalCode, a.startedDate, a.endedDate, a.addressPrice "
			+ "FROM User u " + "JOIN u.bookOneToOne b " + "JOIN u.profile p " + "JOIN p.address a "
			+ "WHERE (:username IS NULL OR u.username = :username) "
			+ "AND (:startedDate IS NULL OR a.startedDate = :startedDate) "
			+ "AND (:endedDate IS NULL OR a.endedDate = :endedDate)")
	List<Object[]> fetchUserWithDetails(@Param("username") String username, @Param("startedDate") LocalDate startedDate,
			@Param("endedDate") LocalDate endedDate);
	
	@Query("SELECT u.userId, u.username, u.email,b.startDate, b.endDate, b.bookId, b.price, b.publishedYear, p.profileId, a.city, a.addressId, a.postalCode, a.startedDate, a.endedDate, a.addressPrice "
			+ "FROM User u  JOIN u.bookOneToOne b JOIN u.profile p JOIN p.address a "
			+ "WHERE (:username IS NULL OR u.username = :username) "
			+ "AND (:startedDate IS NULL OR a.startedDate = :startedDate) "
			+ "AND (:endedDate IS NULL OR a.endedDate = :endedDate)")
	List<Object[]> fetchUserWithDetailss(@Param("username") String username, @Param("startedDate") LocalDate startedDate,
			@Param("endedDate") LocalDate endedDate);
	

}
