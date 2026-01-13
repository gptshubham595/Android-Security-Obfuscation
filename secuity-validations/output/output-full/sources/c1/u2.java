package c1;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class u2 extends j3.i implements o3.e {

    /* renamed from: h, reason: collision with root package name */
    public y3.b f854h;

    /* renamed from: i, reason: collision with root package name */
    public int f855i;

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f856j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ ContentResolver f857k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Uri f858l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ v2 f859m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ y3.c f860n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Context f861o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2(ContentResolver contentResolver, Uri uri, v2 v2Var, y3.c cVar, Context context, h3.d dVar) {
        super(2, dVar);
        this.f857k = contentResolver;
        this.f858l = uri;
        this.f859m = v2Var;
        this.f860n = cVar;
        this.f861o = context;
    }

    @Override // o3.e
    public final Object g(Object obj, Object obj2) {
        return ((u2) i((h3.d) obj2, (z3.f) obj)).l(d3.n.f1059a);
    }

    @Override // j3.a
    public final h3.d i(h3.d dVar, Object obj) {
        u2 u2Var = new u2(this.f857k, this.f858l, this.f859m, this.f860n, this.f861o, dVar);
        u2Var.f856j = obj;
        return u2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x007d, code lost:
    
        if (r6.b(r7, r10) == r5) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005d A[Catch: all -> 0x001c, TRY_LEAVE, TryCatch #0 {all -> 0x001c, blocks: (B:7:0x0016, B:18:0x0044, B:22:0x0055, B:24:0x005d, B:14:0x002c, B:17:0x003d), top: B:31:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0080  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x007d -> B:8:0x0019). Please report as a decompilation issue!!! */
    @Override // j3.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object l(java.lang.Object r11) throws java.lang.Throwable {
        /*
            r10 = this;
            int r0 = r10.f855i
            r1 = 2
            r2 = 1
            c1.v2 r3 = r10.f859m
            android.content.ContentResolver r4 = r10.f857k
            i3.a r5 = i3.a.f1753d
            if (r0 == 0) goto L30
            if (r0 == r2) goto L26
            if (r0 != r1) goto L1e
            y3.b r0 = r10.f854h
            java.lang.Object r6 = r10.f856j
            z3.f r6 = (z3.f) r6
            r3.a.M(r11)     // Catch: java.lang.Throwable -> L1c
        L19:
            r11 = r6
            r6 = r0
            goto L44
        L1c:
            r11 = move-exception
            goto L86
        L1e:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L26:
            y3.b r0 = r10.f854h
            java.lang.Object r6 = r10.f856j
            z3.f r6 = (z3.f) r6
            r3.a.M(r11)     // Catch: java.lang.Throwable -> L1c
            goto L55
        L30:
            r3.a.M(r11)
            java.lang.Object r11 = r10.f856j
            z3.f r11 = (z3.f) r11
            android.net.Uri r0 = r10.f858l
            r6 = 0
            r4.registerContentObserver(r0, r6, r3)
            y3.c r0 = r10.f860n     // Catch: java.lang.Throwable -> L1c
            y3.b r6 = new y3.b     // Catch: java.lang.Throwable -> L1c
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L1c
        L44:
            r10.f856j = r11     // Catch: java.lang.Throwable -> L1c
            r10.f854h = r6     // Catch: java.lang.Throwable -> L1c
            r10.f855i = r2     // Catch: java.lang.Throwable -> L1c
            java.lang.Object r0 = r6.b(r10)     // Catch: java.lang.Throwable -> L1c
            if (r0 != r5) goto L51
            goto L7f
        L51:
            r9 = r6
            r6 = r11
            r11 = r0
            r0 = r9
        L55:
            java.lang.Boolean r11 = (java.lang.Boolean) r11     // Catch: java.lang.Throwable -> L1c
            boolean r11 = r11.booleanValue()     // Catch: java.lang.Throwable -> L1c
            if (r11 == 0) goto L80
            r0.c()     // Catch: java.lang.Throwable -> L1c
            android.content.Context r11 = r10.f861o     // Catch: java.lang.Throwable -> L1c
            android.content.ContentResolver r11 = r11.getContentResolver()     // Catch: java.lang.Throwable -> L1c
            java.lang.String r7 = "animator_duration_scale"
            r8 = 1065353216(0x3f800000, float:1.0)
            float r11 = android.provider.Settings.Global.getFloat(r11, r7, r8)     // Catch: java.lang.Throwable -> L1c
            java.lang.Float r7 = new java.lang.Float     // Catch: java.lang.Throwable -> L1c
            r7.<init>(r11)     // Catch: java.lang.Throwable -> L1c
            r10.f856j = r6     // Catch: java.lang.Throwable -> L1c
            r10.f854h = r0     // Catch: java.lang.Throwable -> L1c
            r10.f855i = r1     // Catch: java.lang.Throwable -> L1c
            java.lang.Object r11 = r6.b(r7, r10)     // Catch: java.lang.Throwable -> L1c
            if (r11 != r5) goto L19
        L7f:
            return r5
        L80:
            r4.unregisterContentObserver(r3)
            d3.n r11 = d3.n.f1059a
            return r11
        L86:
            r4.unregisterContentObserver(r3)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: c1.u2.l(java.lang.Object):java.lang.Object");
    }
}
