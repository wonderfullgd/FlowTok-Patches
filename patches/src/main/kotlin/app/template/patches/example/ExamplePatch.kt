
package app.template.patches.example

import app.morphe.patcher.patch.patch
import app.template.patches.shared.Constants.COMPATIBILITY_FLOWTOK

@Suppress("unused")
val flowTokPatch = patch(
    name = "FlowTok",
    description = "FlowTok customization for TikTok",
    default = true
) {
    compatibleWith(COMPATIBILITY_FLOWTOK)

    extendWith("extensions/extension.mpe")
}
