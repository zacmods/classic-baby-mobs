package com.classicbabymobs.model;

import java.util.Map;
import java.util.Set;
import java.util.function.UnaryOperator;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.MeshTransformer;
import net.minecraft.client.model.geom.builders.PartDefinition;

/**
 * The 1.21.11 "baby transformer": shrinks the body, and moves (and optionally scales) the head parts
 * so babies get the classic big-headed look. Minecraft 26.4 removed its own copy
 * (net.minecraft.client.model.BabyModelTransform), so the mod carries this one with the same maths.
 */
public record ClassicBabyTransform(boolean scaleHead, float babyYHeadOffset, float babyZHeadOffset,
        float babyHeadScale, float babyBodyScale, float bodyYOffset, Set<String> headParts) implements MeshTransformer {

    public ClassicBabyTransform(Set<String> headParts) {
        this(false, 5.0f, 2.0f, headParts);
    }

    public ClassicBabyTransform(boolean scaleHead, float babyYHeadOffset, float babyZHeadOffset, Set<String> headParts) {
        this(scaleHead, babyYHeadOffset, babyZHeadOffset, 2.0f, 2.0f, 24.0f, headParts);
    }

    @Override
    public MeshDefinition apply(MeshDefinition mesh) {
        float headScale = this.scaleHead ? 1.5f / this.babyHeadScale : 1.0f;
        float bodyScale = 1.0f / this.babyBodyScale;
        UnaryOperator<PartPose> headTransform = p -> p.translated(0.0f, this.babyYHeadOffset, this.babyZHeadOffset).scaled(headScale, headScale, headScale);
        UnaryOperator<PartPose> bodyTransform = p -> p.translated(0.0f, this.bodyYOffset, 0.0f).scaled(bodyScale, bodyScale, bodyScale);
        MeshDefinition babyMesh = new MeshDefinition();
        for (Map.Entry<String, PartDefinition> entry : mesh.getRoot().getChildren()) {
            String name = entry.getKey();
            PartDefinition part = entry.getValue();
            babyMesh.getRoot().addOrReplaceChild(name, part.transformed(this.headParts.contains(name) ? headTransform : bodyTransform));
        }
        return babyMesh;
    }
}
