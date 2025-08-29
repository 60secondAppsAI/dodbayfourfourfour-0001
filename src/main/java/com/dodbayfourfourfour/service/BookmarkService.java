package com.dodbayfourfourfour.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.dodbayfourfourfour.domain.Bookmark;
import com.dodbayfourfourfour.dto.BookmarkDTO;
import com.dodbayfourfourfour.dto.BookmarkSearchDTO;
import com.dodbayfourfourfour.dto.BookmarkPageDTO;
import com.dodbayfourfourfour.dto.BookmarkConvertCriteriaDTO;
import com.dodbayfourfourfour.service.GenericService;
import com.dodbayfourfourfour.dto.common.RequestDTO;
import com.dodbayfourfourfour.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface BookmarkService extends GenericService<Bookmark, Integer> {

	List<Bookmark> findAll();

	ResultDTO addBookmark(BookmarkDTO bookmarkDTO, RequestDTO requestDTO);

	ResultDTO updateBookmark(BookmarkDTO bookmarkDTO, RequestDTO requestDTO);

    Page<Bookmark> getAllBookmarks(Pageable pageable);

    Page<Bookmark> getAllBookmarks(Specification<Bookmark> spec, Pageable pageable);

	ResponseEntity<BookmarkPageDTO> getBookmarks(BookmarkSearchDTO bookmarkSearchDTO);
	
	List<BookmarkDTO> convertBookmarksToBookmarkDTOs(List<Bookmark> bookmarks, BookmarkConvertCriteriaDTO convertCriteria);

	BookmarkDTO getBookmarkDTOById(Integer bookmarkId);







}





