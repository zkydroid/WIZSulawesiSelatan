package com.msd.wiz.wizsulawesiselatan

import com.google.gson.Gson
import com.msd.wiz.wizsulawesiselatan.data.remote.AmilProfileMapper
import com.msd.wiz.wizsulawesiselatan.data.remote.RetrofitClient
import com.msd.wiz.wizsulawesiselatan.data.remote.dto.AmilProfileResponseDto
import com.msd.wiz.wizsulawesiselatan.data.remote.dto.LoginAttributes
import com.msd.wiz.wizsulawesiselatan.data.remote.dto.LoginData
import com.msd.wiz.wizsulawesiselatan.data.remote.dto.LoginRequestDto
import com.msd.wiz.wizsulawesiselatan.data.remote.dto.LoginResponseDto
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.RequestBody.Companion.toRequestBody
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class AuthApiDtoMapperTest {

    private val gson = Gson()

    @Test
    fun wrapJsonApiRequestBodySetsExactContentTypeWithoutCharset() {
        val gsonStyleBody = "{\"data\":{}}".toRequestBody("application/json; charset=UTF-8".toMediaType())
        val wrapped = RetrofitClient.wrapJsonApiRequestBody(gsonStyleBody)
        assertEquals("application/vnd.api+json", wrapped.contentType().toString())
    }

    @Test
    fun loginRequestSerializesToExpectedJsonApiFormat() {
        val request = LoginRequestDto(
            data = LoginData(
                type = "logins",
                attributes = LoginAttributes(
                    email = "zkydroid@gmail.com",
                    password = "secret",
                    deviceName = "postman"
                )
            )
        )
        val json = gson.toJson(request)
        assertTrue(json.contains("\"type\":\"logins\""))
        assertTrue(json.contains("\"email\":\"zkydroid@gmail.com\""))
        assertTrue(json.contains("\"device_name\":\"postman\""))
    }

    @Test
    fun loginResponseAndAmilProfileDeserializeAndMapProperly() {
        val loginJson = """
            {
                "jsonapi": { "version": "1.1" },
                "data": {
                    "type": "users",
                    "id": "2",
                    "attributes": {
                        "name": "Amure",
                        "email": "zkydroid@gmail.com",
                        "roles": [],
                        "access_scope_codes": []
                    },
                    "meta": {
                        "token": "6|PGWC6cHv8EfawcJzSwRpGrKmy2KMJP1nefXsDpMg151f7eac",
                        "token_type": "Bearer"
                    }
                }
            }
        """.trimIndent()

        val profileJson = """
            {
                "jsonapi": { "version": "1.1" },
                "data": {
                    "type": "amils",
                    "id": "2",
                    "attributes": {
                        "user_id": 2,
                        "code": "amurejii",
                        "full_name": "Andi Muhammad Resky",
                        "place_of_birth": "Parepare",
                        "date_of_birth": "1992-06-17",
                        "phone": "081342777091",
                        "avatar_url": "http://103.155.224.225:26076/storage/amil-avatars/2026/12/4edd6d5e-acd0-4e5b-b7ed-8442dc5df206.jpg",
                        "started_at": "2026-12-08",
                        "status": "active",
                        "membership": null,
                        "addresses": [
                            {
                                "id": 1,
                                "address_type": "KTP",
                                "address": "Jalan Syamsul Bahri No. 15",
                                "postal_code": "91111",
                                "is_primary": true
                            },
                            {
                                "id": 2,
                                "address_type": "Domisili",
                                "address": "Jalan Syamsul Bahri No. 15",
                                "postal_code": "91111",
                                "is_primary": false
                            }
                        ],
                        "family_members": [
                            {
                                "id": 1,
                                "relationship_type": "istri",
                                "name": "Rani Sri Septiani",
                                "date_of_birth": "1995-09-07",
                                "notes": null
                            },
                            {
                                "id": 2,
                                "relationship_type": "anak",
                                "name": "Andi Kayyisah Ufairah",
                                "date_of_birth": "2018-12-02",
                                "notes": null
                            },
                            {
                                "id": 3,
                                "relationship_type": "anak",
                                "name": "Andi Khafid Usaid",
                                "date_of_birth": "2020-01-25",
                                "notes": null
                            }
                        ],
                        "educations": [
                            {
                                "id": 3,
                                "education_level_id": 3,
                                "education_level_name": "SMA/SMK",
                                "institution_name": "SMA Negeri 4 Parepare",
                                "graduation_year": 2010
                            },
                            {
                                "id": 4,
                                "education_level_id": 5,
                                "education_level_name": "S1",
                                "institution_name": "Universitas Muhammadiyah Parepare",
                                "graduation_year": 2014
                            }
                        ],
                        "certifications": [],
                        "trainings": [],
                        "assignments": [],
                        "employments": [],
                        "documents": [
                            {
                                "id": 2,
                                "document_type_id": 6,
                                "document_type_name": "Foto",
                                "original_name": "foto wis.jpg",
                                "expires_at": "2026-12-08 00:00:00"
                            },
                            {
                                "id": 3,
                                "document_type_id": 1,
                                "document_type_name": "KTP",
                                "original_name": "KTP.jpeg",
                                "expires_at": "2026-12-08 00:00:00"
                            }
                        ]
                    }
                }
            }
        """.trimIndent()

        val loginDto = gson.fromJson(loginJson, LoginResponseDto::class.java)
        val profileDto = gson.fromJson(profileJson, AmilProfileResponseDto::class.java)

        assertEquals("6|PGWC6cHv8EfawcJzSwRpGrKmy2KMJP1nefXsDpMg151f7eac", loginDto.data.meta?.token)
        assertEquals("Bearer", loginDto.data.meta?.tokenType)
        assertEquals("zkydroid@gmail.com", loginDto.data.attributes.email)

        val amil = AmilProfileMapper.toDomain(profileDto.data, loginDto.data)
        assertEquals("amurejii", amil.idAmil)
        assertEquals("Andi Muhammad Resky", amil.pribadi.nama)
        assertEquals("Parepare", amil.pribadi.tempatLahir)
        assertEquals("1992-06-17", amil.pribadi.tanggalLahir)
        assertEquals("081342777091", amil.nomorTelepon)
        assertEquals("zkydroid@gmail.com", amil.email)
        assertEquals("Rani Sri Septiani", amil.keluarga.namaIstriSuami)
        assertEquals(2, amil.keluarga.daftarAnak.size)
        assertEquals("S1", amil.pendidikan.tingkatTerakhir)
        assertEquals("Universitas Muhammadiyah Parepare", amil.pendidikan.institusiSekolah)
        assertEquals("2014", amil.pendidikan.tahunLulus)
        assertTrue(amil.berkas.fotoKtpStatus.contains("KTP.jpeg"))
        assertNotNull(amil.berkas.fotoProfilUrl)
    }
}
