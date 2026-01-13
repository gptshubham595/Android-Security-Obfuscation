package androidx.compose.ui.graphics;

import h0.m;
import n0.a0;
import n0.o;
import n0.v;
import n0.y;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class a {
    public static m a(m mVar, float f4, y yVar, int i4) {
        if ((i4 & 32) != 0) {
            f4 = 0.0f;
        }
        float f5 = f4;
        long j4 = a0.f2250a;
        if ((i4 & 2048) != 0) {
            yVar = v.f2279a;
        }
        long j5 = o.f2274a;
        return b(mVar, f5, j4, yVar, false, j5, j5);
    }

    public static final m b(m mVar, float f4, long j4, y yVar, boolean z4, long j5, long j6) {
        return mVar.c(new GraphicsLayerElement(f4, j4, yVar, z4, j5, j6));
    }
}
