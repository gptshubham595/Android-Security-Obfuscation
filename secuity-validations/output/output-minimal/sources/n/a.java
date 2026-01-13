package n;

import o0.k;
import p0.i1;
import p0.v1;
import y1.s;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class a implements v1 {

    /* renamed from: a, reason: collision with root package name */
    private final b f3541a;

    /* renamed from: b, reason: collision with root package name */
    private final b f3542b;

    /* renamed from: c, reason: collision with root package name */
    private final b f3543c;

    /* renamed from: d, reason: collision with root package name */
    private final b f3544d;

    public a(b bVar, b bVar2, b bVar3, b bVar4) {
        this.f3541a = bVar;
        this.f3542b = bVar2;
        this.f3543c = bVar3;
        this.f3544d = bVar4;
    }

    @Override // p0.v1
    public final i1 a(long j5, s sVar, y1.d dVar) {
        float fA = this.f3541a.a(j5, dVar);
        float fA2 = this.f3542b.a(j5, dVar);
        float fA3 = this.f3543c.a(j5, dVar);
        float fA4 = this.f3544d.a(j5, dVar);
        float fG = k.g(j5);
        float f5 = fA + fA4;
        if (f5 > fG) {
            float f6 = fG / f5;
            fA *= f6;
            fA4 *= f6;
        }
        float f7 = fA2 + fA3;
        if (f7 > fG) {
            float f8 = fG / f7;
            fA2 *= f8;
            fA3 *= f8;
        }
        if (fA >= 0.0f && fA2 >= 0.0f && fA3 >= 0.0f && fA4 >= 0.0f) {
            return b(j5, fA, fA2, fA3, fA4, sVar);
        }
        throw new IllegalArgumentException(("Corner size in Px can't be negative(topStart = " + fA + ", topEnd = " + fA2 + ", bottomEnd = " + fA3 + ", bottomStart = " + fA4 + ")!").toString());
    }

    public abstract i1 b(long j5, float f5, float f6, float f7, float f8, s sVar);

    public final b c() {
        return this.f3543c;
    }

    public final b d() {
        return this.f3544d;
    }

    public final b e() {
        return this.f3542b;
    }

    public final b f() {
        return this.f3541a;
    }
}
