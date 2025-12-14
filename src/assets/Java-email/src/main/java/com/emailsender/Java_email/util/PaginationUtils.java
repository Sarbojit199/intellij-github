package com.emailsender.Java_email.util;

import com.emailsender.Java_email.dto.response.PageResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.util.List;
import java.util.function.Function;

import static javax.swing.text.StyleConstants.Size;

public class PaginationUtils {
  private PaginationUtils(){



  }

  public static Pageable createPageRequest(int page, int size, String sortBy){

    return PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, sortBy));

  }

  public static Pageable createPageRequest(int page, int size){
    return PageRequest.of(page,size);
  }

  public static <T, R> PageResponse<R> toPageResponse(Page<T> page, Function<T, R> mapper){
    List<R> content = page.getContent().stream().map(mapper).toList();
    return new PageResponse<>(content, page.getTotalElements(), page.getTotalPages(), page.getNumber(), page.getSize());


  }

  public static <R> PageResponse<R> toPageResponse(Page<?> page, List<R> mapppedContent){
    return new PageResponse<>(mapppedContent, page.getTotalElements(), page.getTotalPages(), page.getNumber(), page.getSize());

  }


}
