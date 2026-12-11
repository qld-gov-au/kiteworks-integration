package au.gov.qld.ssq.kiteworks;

import com.kiteworks.client.ApiClient;
import com.kiteworks.client.api.ActivitiesApi;
import com.kiteworks.client.api.FilesApi;
import com.kiteworks.client.api.FoldersApi;
import com.kiteworks.client.api.UploadsApi;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;


public class KiteworksServiceTest {

    private KiteworksConfig kiteworksConfig;

    @Mock
    private ApiClient apiClient;

    private KiteworksService kiteworksService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        kiteworksConfig = new KiteworksConfig();


        // Mocking ApiClient creation to avoid actual instantiation
        kiteworksConfig.withAuthorizationGrantType("jwt");
        kiteworksConfig.withIssuer("abc");
        kiteworksConfig.withPrivateKey("abc123");
        kiteworksConfig.setAudience("abc222");
        kiteworksConfig.withUsername("username");
        kiteworksConfig.withBaseUri("https://kiteworks.dcj.nsw.gov.au/");
        kiteworksConfig.withClientId("client-id");
        kiteworksConfig.withClientSecret("client-secret");
        kiteworksConfig.withScope("*/*/*");

        kiteworksService = new KiteworksService(kiteworksConfig);

        when(apiClient.getBaseUri()).thenReturn("https://kiteworks.dcj.nsw.gov.au/");
    }

    @Test
    void testKiteworksDefaultApiClient() {
        ApiClient apiClient = kiteworksService.kiteworksDefaultApiClient();
        assertThat(apiClient).isNotNull();
    }

    @Test
    void testActivitiesApi() {
        ActivitiesApi activitiesApi = kiteworksService.activitiesApi();
        assertThat(activitiesApi).isNotNull();
    }

    @Test
    void testFoldersApi() {
        FoldersApi foldersApi = kiteworksService.foldersApi();
        assertThat(foldersApi).isNotNull();
    }

    @Test
    void testFilesApi() {
        FilesApi filesApi = kiteworksService.filesApi();
        assertThat(filesApi).isNotNull();
    }

    @Test
    void testUploadsApi() {
        UploadsApi uploadsApi = kiteworksService.uploadsApi();
        assertThat(uploadsApi).isNotNull();
    }
}
