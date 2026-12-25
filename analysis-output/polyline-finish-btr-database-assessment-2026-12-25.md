# Polyline Finish -> BlockTableRecord -> Database: focused investigation

Date: 2026-12-25
Scope: static analysis only; no HOK HOK source or algorithm changes.
Binary: extracted/libgstarcadmc.so (ARM64)

## Executive result

The persistent polyline-append operation is **not yet proven**. Several candidates have now been classified more carefully, and two false positives have been removed. The current evidence identifies internal list/cache mutations, but does not yet demonstrate the final OdDbDatabase-owned entity registration or returned ObjectId/handle.

## Verified class/vtable mappings

- OdDbPolyline address point 0x342f290, slot +0x118 -> 0x1f38150.
- OdDbBlockTableRecordImpl address point 0x33eb880, slot +0x198 -> 0x2037f7c.
- OdDbBlockTableRecordImpl slot +0xa0 -> 0x1845ca4 (linked-list insertion-shaped method).
- OdDbBlockTableRecord address point 0x3411138, slot +0x2b8 -> 0x1e0a92c (Ghidra function entry resolves to 0x1e0a280).
- OdDbDatabaseImpl address point 0x3443030, slot +0x110 -> 0x207b468.

## Candidate classifications

### 0x1f38150 — OdDbPolyline +0x118
This is a virtual method on OdDbPolyline, but its decompiled body is not proof of Finish or database insertion. It handles polyline-owned geometry/vertex data and reference-counted temporary records.

### 0x2037f7c — OdDbBlockTableRecordImpl +0x198
The function writes a 24-byte record into an array indexed by an element counter, adjusts a reference count, and invokes helper 0x184ef74. This is a real implementation-vtable method, but the body alone does not establish that it adds a new entity to the database's owning block table record.

### 0x1845ca4 — OdDbBlockTableRecordImpl +0xa0
The body updates a linked-list structure: head/tail links, per-node links, and a count. It is a credible list insertion primitive. However, the semantic identity of the list and the inserted node has not yet been established. It must not be equated with appendOdDbEntity without tracing the receiver and object payload.

### 0x1e0a92c / function entry 0x1e0a280 — OdDbBlockTableRecord +0x2b8
The function body maintains a keyed tree/cache and reference counts associated with an object/context. This is not sufficient evidence for entity insertion.

### 0x2748f88
Removed as an append candidate. It is inside 0x2748f48, whose body performs OpenGL texture/parameter setup (including GL constants such as 0xde1, 0x2801, 0x2800, 0x2802 and 0x2803). This is a rendering path, not persistent database insertion.

### 0x2743178 -> 0x27495ac / 0x273875c
This dispatch leaf selects either 0x27495ac (which delegates to the rendering routine 0x2748f48) or 0x273875c (which manipulates rendering state and calls 0x2731334). Neither branch currently establishes a database commit. This path is therefore not accepted as Finish-to-database proof.

## What remains unproven

1. Which callsite invokes 0x1845ca4 with a receiver proven to be the owning OdDbBlockTableRecordImpl and a payload proven to be the newly created OdDbPolyline.
2. Whether that insertion is only an internal registration/list operation or the actual database ownership handoff.
3. The downstream call or state change in OdDbDatabaseImpl (including any ObjectId/handle assignment and owner link).
4. The exact Finish versus Close versus Cancel branch split before the persistent handoff.

## Next analysis target

Build a receiver-and-payload-aware trace for the strongest 0x1845ca4 virtual callsites, beginning with 0x2738d80, and cross-check each against the PlineJig Finish/accept path. Track:
- the receiver's runtime vtable/type,
- the object pointer passed as the list node/payload,
- whether that object is an OdDbPolyline,
- owner/database pointer propagation,
- returned ObjectId/handle or equivalent database state.

Do not infer success from slot offset alone. In particular, do not treat 0x2748f88 as a commit callsite.

## Safety boundary

No edits were made to HOK HOK, its source tree, native engine, or algorithms. This report documents static analysis in surveyingpro-new only.
