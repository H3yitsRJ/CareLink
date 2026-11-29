
package com.example.carelink.data

import com.example.carelink.model.CarePermission
import com.example.carelink.model.CaregiverAccess

class CaregiverAccessDeniedException(
    message: String = "Access denied: insufficient permissions"
) : SecurityException(message)

class CaregiverAuthorization(
    private val findGrant: (patientId: String, actorId: String) -> CaregiverAccess?
) {
    fun check(
        patientId: String,
        actorId: String?,
        permission: CarePermission
    ): Result<Unit> {
        if (patientId.isBlank() || actorId.isNullOrBlank()) {
            return denied()
        }

        // Patients can access their own records.
        if (actorId == patientId) {
            return Result.success(Unit)
        }

        val grant = try {
            findGrant(patientId, actorId)
        } catch (error: Exception) {
            return Result.failure(error)
        }

        if (
            grant == null ||
            grant.patientId != patientId ||
            grant.caregiverId != actorId ||
            !grant.allows(permission)
        ) {
            return denied()
        }

        return Result.success(Unit)
    }

    private fun denied(): Result<Unit> =
        Result.failure(CaregiverAccessDeniedException())
}
