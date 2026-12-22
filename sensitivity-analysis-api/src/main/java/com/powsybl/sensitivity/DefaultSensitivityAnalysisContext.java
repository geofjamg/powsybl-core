/*
 * Copyright (c) 2026, RTE (http://www.rte-france.com)
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at http://mozilla.org/MPL/2.0/.
 * SPDX-License-Identifier: MPL-2.0
 */
package com.powsybl.sensitivity;

import com.powsybl.iidm.network.Network;

import java.util.Objects;

/**
 * A context which keeps nothing but the network and the parameters: the one of the providers which do not prepare
 * anything, and a base class for the others.
 *
 * @author Geoffroy Jamgotchian {@literal <geoffroy.jamgotchian at rte-france.com>}
 */
public class DefaultSensitivityAnalysisContext implements SensitivityAnalysisContext {

    private final Network network;

    private final String workingVariantId;

    private final SensitivityAnalysisParameters parameters;

    private boolean closed = false;

    public DefaultSensitivityAnalysisContext(Network network, String workingVariantId, SensitivityAnalysisParameters parameters) {
        this.network = Objects.requireNonNull(network, "Network should not be null");
        this.workingVariantId = Objects.requireNonNull(workingVariantId, "Working variant ID should not be null");
        this.parameters = Objects.requireNonNull(parameters, "Sensitivity analysis parameters should not be null");
    }

    @Override
    public Network getNetwork() {
        return network;
    }

    @Override
    public String getWorkingVariantId() {
        return workingVariantId;
    }

    @Override
    public SensitivityAnalysisParameters getParameters() {
        return parameters;
    }

    @Override
    public void close() {
        closed = true;
    }

    @Override
    public boolean isClosed() {
        return closed;
    }
}
