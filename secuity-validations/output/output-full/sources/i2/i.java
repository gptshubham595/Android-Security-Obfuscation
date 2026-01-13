package i2;

import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import c1.d0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class i extends h {
    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final void addExtraDataToAccessibilityNodeInfo(int i4, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
        ((d0) this.f1752a.f335f).b(i4, new g(accessibilityNodeInfo), str, bundle);
    }
}
