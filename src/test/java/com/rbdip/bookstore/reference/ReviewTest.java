package com.rbdip.bookstore.reference;

import com.rbdip.bookstore.review.Review;
import com.rbdip.bookstore.review.ReviewController;
import com.rbdip.bookstore.review.ReviewService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.List;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class ReviewControllerTest {

    @Mock
    private ReviewService reviewService;

    @InjectMocks
    private ReviewController reviewController;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(reviewController).build();
    }


    @Test
    void addReview_returnsCreatedStatusAndId() throws Exception {
        Review saved = reviewWithId(42L);
        when(reviewService.addReview(1L, "Alice", 5, "Great!"))
                .thenReturn(saved);

        mockMvc.perform(post("/products/1/reviews")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                            {"authorName":"Alice","rating":5,"comment":"Great!"}
                            """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(42));
    }

    @Test
    void addReview_passesAllFieldsFromBodyToService() throws Exception {
        Review saved = reviewWithId(1L);
        when(reviewService.addReview(anyLong(), anyString(), anyInt(), anyString()))
                .thenReturn(saved);

        mockMvc.perform(post("/products/7/reviews")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                            {"authorName":"Bob","rating":3,"comment":"ok"}
                            """))
                .andExpect(status().isCreated());

        verify(reviewService).addReview(7L, "Bob", 3, "ok");
    }

    @Test
    void addReview_acceptsMissingComment() throws Exception {
        Review saved = reviewWithId(42L);
        when(reviewService.addReview(1L, "Alice", 5, null))
                .thenReturn(saved);

        mockMvc.perform(post("/products/1/reviews")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                            {"authorName":"Alice","rating":5}
                            """))
                .andExpect(status().isCreated());

        verify(reviewService).addReview(1L, "Alice", 5, null);
    }


    @Test
    void listReviews_returnsEmptyArrayWhenNoReviews() throws Exception {
        when(reviewService.listReviews(1L)).thenReturn(List.of());

        mockMvc.perform(get("/products/1/reviews"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(0));
    }

    @Test
    void listReviews_mapsAllFields() throws Exception {
        Review review = mockReview("Alice", 5, "Great!");
        when(reviewService.listReviews(1L)).thenReturn(List.of(review));

        mockMvc.perform(get("/products/1/reviews"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].authorName").value("Alice"))
                .andExpect(jsonPath("$[0].rating").value(5))
                .andExpect(jsonPath("$[0].comment").value("Great!"));
    }

    @Test
    void listReviews_replacesNullCommentWithEmptyString() throws Exception {
        Review review = mockReview("Bob", 3, null);
        when(reviewService.listReviews(1L)).thenReturn(List.of(review));

        mockMvc.perform(get("/products/1/reviews"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].comment").value(""));  // ← ключевая мутация
    }

    private static Review reviewWithId(Long id) {
        Review r = mock(Review.class);
        when(r.getId()).thenReturn(id);
        return r;
    }

    private static Review mockReview(String author, int rating, String comment) {
        Review r = mock(Review.class);
        when(r.getAuthorName()).thenReturn(author);
        when(r.getRating()).thenReturn(rating);
        when(r.getComment()).thenReturn(comment);
        return r;
    }
}