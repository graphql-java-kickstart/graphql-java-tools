package graphql.kickstart.tools.util

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Test
import java.lang.reflect.ParameterizedType

class ParameterizedTypeImplTest {

    private class Model {
        val names: List<String> = emptyList()
    }

    @Test
    fun `a resolved type and a reflected type are interchangeable as map keys`() {
        val reflected = Model::class.java.getDeclaredField("names").genericType as ParameterizedType
        val resolved = ParameterizedTypeImpl(List::class.java, arrayOf(String::class.java), null)

        assertEquals(reflected, resolved)
        assertEquals(resolved, reflected)
        val types = hashMapOf<ParameterizedType, String>(reflected to "names")
        assertEquals("names", types[resolved])
    }

    @Test
    fun `different type arguments remain distinct`() {
        val reflected = Model::class.java.getDeclaredField("names").genericType as ParameterizedType
        val resolved = ParameterizedTypeImpl(List::class.java, arrayOf(Int::class.javaObjectType), null)

        assertFalse(resolved == reflected)
    }
}
