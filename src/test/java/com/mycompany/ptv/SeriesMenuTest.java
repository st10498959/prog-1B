/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ptv;
import com.mycompany.ptv.Menu;
import com.mycompany.ptv.Series;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.lang.reflect.Method;

/**
 *
 * @author Student
 */
public class SeriesMenuTest {
     private Menu seriesMenu;
    
    @BeforeEach
    public void setUp() {
        seriesMenu = new Menu();
    }
    
    @Test
    public void TestSearchSeries() throws Exception {
        // Use reflection to access private findSeriesById method
        Method findMethod = Menu.class.getDeclaredMethod("findSeriesById", String.class);
        findMethod.setAccessible(true);
        
        String seriesId = "S01";
        Series foundSeries = (Series) findMethod.invoke(seriesMenu, seriesId);
        
        assertNotNull(foundSeries, "Series should be found");
        assertEquals("S01", foundSeries.getSeriesId(), "Series ID should match");
        assertEquals("Teen Wolf", foundSeries.getSeriesName(), "Series name should match");
    }
    
    @Test
    public void TestSearchSeries_SeriesNotFound() throws Exception {
        Method findMethod = Menu.class.getDeclaredMethod("findSeriesById", String.class);
        findMethod.setAccessible(true);
        
        String nonExistentId = "S99";
        Series foundSeries = (Series) findMethod.invoke(seriesMenu, nonExistentId);
        
        assertNull(foundSeries, "Series should not be found");
    }
    
    @Test
    public void TestUpdateSeries() throws Exception {
        Method findMethod = Menu.class.getDeclaredMethod("findSeriesById", String.class);
        findMethod.setAccessible(true);
        
        String seriesId = "S01";
        Series seriesToUpdate = (Series) findMethod.invoke(seriesMenu, seriesId);
        
        assertNotNull(seriesToUpdate, "Series should exist before update");
        
        // Store original values
        String originalName = seriesToUpdate.getSeriesName();
         String originalEpisodes = seriesToUpdate.getNumberOfEpisodes();
        
        // Update series
        seriesToUpdate.setSeriesName("Updated Teen Wolf");
        seriesToUpdate.setNumberOfEpisodes(30);
        
        // Verify updates
        assertEquals("Updated Teen Wolf", seriesToUpdate.getSeriesName(), "Series name should be updated");
        assertEquals(30, seriesToUpdate.getNumberOfEpisodes(), "Number of episodes should be updated");
        
        // Restore original values
        seriesToUpdate.setSeriesName(originalName);
        seriesToUpdate.setNumberOfEpisodes(originalEpisodes);
    }
    
    @Test
    public void TestDeleteSeries_SeriesNotFound() throws Exception {
        Method findMethod = Menu.class.getDeclaredMethod("findSeriesById", String.class);
        findMethod.setAccessible(true);
        
        String nonExistentId = "S99";
        Series seriesToDelete = (Series) findMethod.invoke(seriesMenu, nonExistentId);
        
        assertNull(seriesToDelete, "Cannot delete a series that doesn't exist");
    }
    
    @Test
    public void TestSeriesAgeRestriction_AgeValid() throws Exception {
        // Test age validation using reflection
        Method ageMethod = Menu.class.getDeclaredMethod("getValidAgeRestriction", String.class);
        ageMethod.setAccessible(true);
        
        // These should not throw exceptions (valid ages)
        String result12 = (String) ageMethod.invoke(seriesMenu, "12");
        String result16 = (String) ageMethod.invoke(seriesMenu, "16");
        String result18 = (String) ageMethod.invoke(seriesMenu, "18");
        
        assertNotNull(result12);
        assertNotNull(result16);
        assertNotNull(result18);
    }
    
    @Test
    public void TestSeriesAgeRestriction_SeriesAgeInvalid() {
        // Test that invalid ages cause exceptions
        assertThrows(Exception.class, () -> {
            Method ageMethod = Menu.class.getDeclaredMethod("getValidAgeRestriction", String.class);
            ageMethod.setAccessible(true);
            ageMethod.invoke(seriesMenu, "1"); // Should cause exception
        });
        
        assertThrows(Exception.class, () -> {
            Method ageMethod = Menu.class.getDeclaredMethod("getValidAgeRestriction", String.class);
            ageMethod.setAccessible(true);
            ageMethod.invoke(seriesMenu, "abc"); // Should cause exception
        });
    }
    
}
