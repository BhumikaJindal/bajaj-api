package com.bajaj.oa;

import com.bajaj.oa.dto.BfhlRequest;
import com.bajaj.oa.dto.BfhlResponse;
import com.bajaj.oa.service.BfhlServiceImpl;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import static org.junit.jupiter.api.Assertions.*;

class BfhlServiceTest {

    private final BfhlServiceImpl service = new BfhlServiceImpl();

    @Test
    void testProcessData_ExampleA() {
        BfhlRequest request = new BfhlRequest();
        request.setData(Arrays.asList("a", "1", "334", "4", "R", "$"));

        BfhlResponse response = service.processData(request);

        assertTrue(response.isIs_success());
        assertEquals(Arrays.asList("1"), response.getOdd_numbers());
        assertEquals(Arrays.asList("334", "4"), response.getEven_numbers());
        assertEquals(Arrays.asList("A", "R"), response.getAlphabets());
        assertEquals(Arrays.asList("$"), response.getSpecial_characters());
        assertEquals("339", response.getSum());
        assertEquals("Ra", response.getConcat_string());
    }
}
