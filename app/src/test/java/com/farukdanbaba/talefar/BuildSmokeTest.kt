package com.farukdanbaba.talefar

import org.junit.Assert.assertEquals
import org.junit.Test

/** Pipeline smoke test: proves unit tests compile and run in CI. Real tests start in Phase 3. */
class BuildSmokeTest {
    @Test
    fun unitTestPipelineRuns() {
        assertEquals(4, 2 + 2)
    }
}
