package androidx.emoji2.text;

import android.graphics.Typeface;
import android.util.SparseArray;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    private final q2.b f1065a;

    /* renamed from: b, reason: collision with root package name */
    private final char[] f1066b;

    /* renamed from: c, reason: collision with root package name */
    private final a f1067c = new a(1024);

    /* renamed from: d, reason: collision with root package name */
    private final Typeface f1068d;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static class a {

        /* renamed from: a, reason: collision with root package name */
        private final SparseArray f1069a;

        /* renamed from: b, reason: collision with root package name */
        private o f1070b;

        private a() {
            this(1);
        }

        a a(int i5) {
            SparseArray sparseArray = this.f1069a;
            if (sparseArray == null) {
                return null;
            }
            return (a) sparseArray.get(i5);
        }

        final o b() {
            return this.f1070b;
        }

        void c(o oVar, int i5, int i6) {
            a aVarA = a(oVar.b(i5));
            if (aVarA == null) {
                aVarA = new a();
                this.f1069a.put(oVar.b(i5), aVarA);
            }
            if (i6 > i5) {
                aVarA.c(oVar, i5 + 1, i6);
            } else {
                aVarA.f1070b = oVar;
            }
        }

        a(int i5) {
            this.f1069a = new SparseArray(i5);
        }
    }

    private n(Typeface typeface, q2.b bVar) {
        this.f1068d = typeface;
        this.f1065a = bVar;
        this.f1066b = new char[bVar.k() * 2];
        a(bVar);
    }

    private void a(q2.b bVar) {
        int iK = bVar.k();
        for (int i5 = 0; i5 < iK; i5++) {
            o oVar = new o(this, i5);
            Character.toChars(oVar.f(), this.f1066b, i5 * 2);
            h(oVar);
        }
    }

    public static n b(Typeface typeface, ByteBuffer byteBuffer) {
        try {
            g2.d.a("EmojiCompat.MetadataRepo.create");
            return new n(typeface, m.b(byteBuffer));
        } finally {
            g2.d.b();
        }
    }

    public char[] c() {
        return this.f1066b;
    }

    public q2.b d() {
        return this.f1065a;
    }

    int e() {
        return this.f1065a.l();
    }

    a f() {
        return this.f1067c;
    }

    Typeface g() {
        return this.f1068d;
    }

    void h(o oVar) {
        j2.c.d(oVar, "emoji metadata cannot be null");
        j2.c.a(oVar.c() > 0, "invalid metadata codepoint length");
        this.f1067c.c(oVar, 0, oVar.c() - 1);
    }
}
