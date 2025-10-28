import { Component, input } from '@angular/core';
import { RouterModule } from '@angular/router';

import SharedModule from 'app/shared/shared.module';
import { IDynamicObject } from '../dynamic-object.model';

@Component({
  selector: 'jhi-dynamic-object-detail',
  templateUrl: './dynamic-object-detail.component.html',
  imports: [SharedModule, RouterModule],
})
export class DynamicObjectDetailComponent {
  dynamicObject = input<IDynamicObject | null>(null);

  previousState(): void {
    window.history.back();
  }
}
